package com.example.tienda_online.service;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.*;
import com.example.tienda_online.repository.OrderRepository;
import com.example.tienda_online.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<Order> findByUserId(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @Transactional
    public Order crearPedido(AppUser user, List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new BusinessException("El pedido debe contener al menos un producto");
        }

        Order order = new Order();
        order.setUser(user);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        for (OrderItem item : items) {
            Product product = productRepository.findById(item.getProduct().getId())
                    .orElseThrow(() -> new BusinessException("Producto no encontrado"));

            if (product.getStock() < item.getQuantity()) {
                throw new BusinessException("Stock insuficiente para: " + product.getName()
                        + " (disponible: " + product.getStock() + ")");
            }

            // Descontar stock
            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);

            // Guardar precio actual y enlazar con el pedido
            item.setUnitPrice(product.getPrice());
            item.setOrder(order);
            order.getItems().add(item);
        }

        return orderRepository.save(order);
    }

    // Total calculado dinámicamente (no se guarda en BD)
    public BigDecimal calcularTotal(Order order) {
        return order.getItems().stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Transactional
    public void cancelarPedido(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new BusinessException("Pedido no encontrado"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BusinessException("Solo se pueden cancelar pedidos en estado PENDING");
        }

        // Devolver stock de cada línea
        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        }

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    public void cambiarEstado(Long orderId, OrderStatus nuevoEstado) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new BusinessException("Pedido no encontrado"));
        order.setStatus(nuevoEstado);
        orderRepository.save(order);
    }
}
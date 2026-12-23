package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.OrderItem;
import com.example.tienda_online.repository.OrderItemRepository;

@Service
public class OrderItemService {

    private final OrderItemRepository repository;

    public OrderItemService(OrderItemRepository repository) {
        this.repository = repository;
    }

    public List<OrderItem> obtenerTodos() {
        return repository.findAll();
    }

    public OrderItem obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public OrderItem guardar(OrderItem ordenarItem) {
        return repository.save(ordenarItem);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
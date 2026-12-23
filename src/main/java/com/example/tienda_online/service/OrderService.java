package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.Order;
import com.example.tienda_online.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> obtenerTodos() {
        return repository.findAll();
    }

    public Order obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Order guardar(Order orden) {
        return repository.save(orden);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
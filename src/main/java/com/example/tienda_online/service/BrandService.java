package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.Brand;
import com.example.tienda_online.repository.BrandRepository;

@Service
public class BrandService {

    private final BrandRepository repository;

    public BrandService(BrandRepository repository) {
        this.repository = repository;
    }

    public List<Brand> obtenerTodos() {
        return repository.findAll();
    }

    public Brand obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Brand guardar(Brand marca) {
        return repository.save(marca);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
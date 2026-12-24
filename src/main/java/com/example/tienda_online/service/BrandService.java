package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.Brand;
import com.example.tienda_online.repository.BrandRepository;

@Service
public class BrandService {

    private final BrandRepository repository;

    public BrandService(BrandRepository repository) {
        this.repository = repository;
    }

    public List<Brand> findAll() {
        return repository.findAll();
    }

    public Brand findById(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Brand save(Brand marca) {
        return repository.save(marca);
    }

    public void delete(Long id) {
        Brand brand = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Marca no encontrada"));

        if (!brand.getProducts().isEmpty()) {
            throw new BusinessException("No se puede eliminar la marca porque tiene productos asociados");
        }

        repository.delete(brand);
    }
}
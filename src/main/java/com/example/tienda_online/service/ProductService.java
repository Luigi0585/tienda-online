package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.Product;
import com.example.tienda_online.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Product save(Product producto) {
        return repository.save(producto);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Método que resuelve los filtros de la vista.
    /*public List<Product> filtrar(Long categoryId, String q) {
        if (categoryId != null && q != null && !q.isBlank()) {
            return repository.findByCategoryId(categoryId).stream()
                    .filter(p -> p.getName().toLowerCase().contains(q.toLowerCase()))
                    .toList();
        }
        if (categoryId != null) {
            return repository.findByCategoryId(categoryId);
        }
        if (q != null && !q.isBlank()) {
            return repository.findByNameContainingIgnoreCase(q);
        }
        return repository.findAll();
    }*/

    // Filtro unificado para SSR (categoryId, q) y API REST (categoryId, brandId, q)
    public List<Product> filtrar(Long categoryId, Long brandId, String q) {
        return repository.findAll().stream()
                .filter(p -> categoryId == null || p.getCategory().getId().equals(categoryId))
                .filter(p -> brandId == null || p.getBrand().getId().equals(brandId))
                .filter(p -> q == null || q.isBlank() || p.getName().toLowerCase().contains(q.toLowerCase()))
                .toList();
    }

}

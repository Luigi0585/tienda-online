package com.example.tienda_online.service;

import com.example.tienda_online.exception.BusinessException;
import com.example.tienda_online.model.Category;
import com.example.tienda_online.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Category save(Category category) {
        return repository.save(category);
    }

    public void delete(Long id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Categoría no encontrada"));

        if (!category.getProducts().isEmpty()) {
            throw new BusinessException("No se puede eliminar la categoría porque tiene productos asociados");
        }

        repository.delete(category);
    }
}
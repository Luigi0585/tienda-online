package com.example.tienda_online.controller.api;

import com.example.tienda_online.dto.CategoryDTO;
import com.example.tienda_online.dto.ProductDTO;
import com.example.tienda_online.exception.ResourceNotFoundException;
import com.example.tienda_online.model.Category;
import com.example.tienda_online.service.CategoryService;
import com.example.tienda_online.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryApiController {

    private final CategoryService categoryService;
    private final ProductService productService;

    public CategoryApiController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // GET /api/categories
    @GetMapping
    public List<CategoryDTO> getAll() {
        return categoryService.findAll().stream()
                .map(CategoryDTO::fromEntity)
                .toList();
    }

    // GET /api/categories/{id}
    @GetMapping("/{id}")
    public CategoryDTO getById(@PathVariable Long id) {
        Category category = categoryService.findById(id);
        if (category == null) {
            throw new ResourceNotFoundException("Categoría " + id + " no encontrada");
        }
        return CategoryDTO.fromEntity(category);
    }

    // GET /api/categories/{id}/products
    @GetMapping("/{id}/products")
    public List<ProductDTO> getProductsByCategory(@PathVariable Long id) {
        Category category = categoryService.findById(id);
        if (category == null) {
            throw new ResourceNotFoundException("Categoría " + id + " no encontrada");
        }
        return productService.filtrar(id, null, null).stream()
                .map(ProductDTO::fromEntity)
                .toList();
    }
}
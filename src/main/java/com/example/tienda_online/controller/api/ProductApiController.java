package com.example.tienda_online.controller.api;

import com.example.tienda_online.dto.ProductDTO;
import com.example.tienda_online.exception.ResourceNotFoundException;
import com.example.tienda_online.model.Product;
import com.example.tienda_online.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductApiController {

    private final ProductService productService;

    public ProductApiController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/products (admite ?categoryId=, ?brandId= y ?q=)
    @GetMapping
    public List<ProductDTO> getAll(@RequestParam(required = false) Long categoryId,
                                   @RequestParam(required = false) Long brandId,
                                   @RequestParam(required = false) String q) {
        return productService.filtrar(categoryId, brandId, q).stream()
                .map(ProductDTO::fromEntity)
                .toList();
    }

    // GET /api/products/{id}
    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable Long id) {
        Product product = productService.findById(id);
        if (product == null) {
            throw new ResourceNotFoundException("Producto " + id + " no encontrado");
        }
        return ProductDTO.fromEntity(product);
    }
}
package com.example.tienda_online.dto;

import com.example.tienda_online.model.Product;
import com.example.tienda_online.model.Tag;

import java.math.BigDecimal;
import java.util.List;

public record ProductDTO(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stock,
        String category,
        String brand,
        List<String> tags
) {
    public static ProductDTO fromEntity(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.getCategory() != null ? product.getCategory().getName() : null,
                product.getBrand() != null ? product.getBrand().getName() : null,
                product.getTags().stream().map(Tag::getName).sorted().toList()
        );
    }
}
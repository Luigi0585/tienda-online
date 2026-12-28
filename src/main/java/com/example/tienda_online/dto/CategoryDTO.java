package com.example.tienda_online.dto;

import com.example.tienda_online.model.Category;

public record CategoryDTO(
        Long id,
        String name,
        String description) {
    public static CategoryDTO fromEntity(Category category) {
        return new CategoryDTO(
                category.getId(),
                category.getName(),
                category.getDescription());
    }
}
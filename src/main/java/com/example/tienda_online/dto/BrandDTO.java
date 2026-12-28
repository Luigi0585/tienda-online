package com.example.tienda_online.dto;

import com.example.tienda_online.model.Brand;

public record BrandDTO(
        Long id,
        String name,
        String country
) {
    public static BrandDTO fromEntity(Brand brand) {
        return new BrandDTO(
                brand.getId(),
                brand.getName(),
                brand.getCountry()
        );
    }
}
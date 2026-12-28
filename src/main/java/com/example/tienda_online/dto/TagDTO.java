package com.example.tienda_online.dto;

import com.example.tienda_online.model.Tag;

public record TagDTO(
        Long id,
        String name) {
    public static TagDTO fromEntity(Tag tag) {
        return new TagDTO(
                tag.getId(),
                tag.getName());
    }
}
package com.example.tienda_online.controller.api;

import com.example.tienda_online.dto.TagDTO;
import com.example.tienda_online.service.TagService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagApiController {

    private final TagService tagService;

    public TagApiController(TagService tagService) {
        this.tagService = tagService;
    }

    // GET /api/tags
    @GetMapping
    public List<TagDTO> getAll() {
        return tagService.findAll().stream()
                .map(TagDTO::fromEntity)
                .toList();
    }
}
package com.example.tienda_online.controller.api;

import com.example.tienda_online.dto.BrandDTO;
import com.example.tienda_online.service.BrandService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandApiController {

    private final BrandService brandService;

    public BrandApiController(BrandService brandService) {
        this.brandService = brandService;
    }

    // GET /api/brands
    @GetMapping
    public List<BrandDTO> getAll() {
        return brandService.findAll().stream()
                .map(BrandDTO::fromEntity)
                .toList();
    }
}
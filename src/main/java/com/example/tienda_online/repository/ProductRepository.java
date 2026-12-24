package com.example.tienda_online.repository;

import com.example.tienda_online.model.Product;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Override
    @EntityGraph(attributePaths = {"category", "brand", "tags"})
    List<Product> findAll();

    @EntityGraph(attributePaths = {"category", "brand", "tags"})
    List<Product> findByNameContainingIgnoreCase(String name);

    @EntityGraph(attributePaths = {"category", "brand", "tags"})
    List<Product> findByCategoryId(Long categoryId);

    @EntityGraph(attributePaths = {"category", "brand", "tags"})
    List<Product> findByBrandId(Long brandId);

    List<Product> findByTagsId(Long tagId);
}

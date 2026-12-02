package com.example.products.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.products.Model.ProductEntity;

@Repository
public interface ProductRepository
        extends JpaRepository<ProductEntity, Integer> {

    // Search products by category
    List<ProductEntity> findByCategoryIgnoreCase(String category);

    // Search products by brand
    List<ProductEntity> findByBrandIgnoreCase(String brand);

    // Find products below specified quantity
    List<ProductEntity> findByQuantityLessThan(int quantity);

    // Find available products
    List<ProductEntity> findByAvailabilityTrue();
}
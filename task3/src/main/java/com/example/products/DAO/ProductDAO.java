package com.example.products.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.products.Model.ProductEntity;
import com.example.products.Repository.ProductRepository;

@Component
public class ProductDAO {

    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    // Save product
    public ProductEntity save(ProductEntity product) {
        return repository.save(product);
    }

    // Get all products
    public List<ProductEntity> findAll() {
        return repository.findAll();
    }

    // Get product by ID
    public Optional<ProductEntity> findById(int id) {
        return repository.findById(id);
    }

    // Delete product
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    // Search by category
    public List<ProductEntity> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    // Search by brand
    public List<ProductEntity> findByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    // Search low-stock products
    public List<ProductEntity> findLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    // Get available products
    public List<ProductEntity> findAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}
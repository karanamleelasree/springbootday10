package com.example.products.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.products.Model.ProductEntity;
import com.example.products.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // 1. Add product
    @PostMapping
    public ProductEntity addProduct(@RequestBody ProductEntity product) {
        return service.addProduct(product);
    }

    // 2. Get all products
    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return service.getAllProducts();
    }

    // 3. Get product by ID
    @GetMapping("/{id}")
    public ProductEntity getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // 4. Update product
    @PutMapping("/{id}")
    public ProductEntity updateProduct(
            @PathVariable int id,
            @RequestBody ProductEntity product) {

        return service.updateProduct(id, product);
    }

    // 5. Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }

    // 6. Search by category
    @GetMapping("/category/{category}")
    public List<ProductEntity> getProductsByCategory(
            @PathVariable String category) {

        return service.getProductsByCategory(category);
    }

    // 7. Search by brand
    @GetMapping("/brand/{brand}")
    public List<ProductEntity> getProductsByBrand(
            @PathVariable String brand) {

        return service.getProductsByBrand(brand);
    }

    // 8. Find low-stock products
    @GetMapping("/low-stock/{quantity}")
    public List<ProductEntity> getLowStockProducts(
            @PathVariable int quantity) {

        return service.getLowStockProducts(quantity);
    }

    // 9. Find available products
    @GetMapping("/available")
    public List<ProductEntity> getAvailableProducts() {
        return service.getAvailableProducts();
    }
}
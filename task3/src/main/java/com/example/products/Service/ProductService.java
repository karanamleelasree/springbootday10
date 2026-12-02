package com.example.products.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.products.DAO.ProductDAO;
import com.example.products.Model.ProductEntity;

@Service
public class ProductService {

    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    // Validate product details
    private void validateProduct(ProductEntity product) {

        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new RuntimeException("Product price must be greater than zero");
        }

        if (product.getQuantity() == null || product.getQuantity() < 0) {
            throw new RuntimeException("Product quantity cannot be negative");
        }
    }

    // Update availability based on stock
    private void updateAvailability(ProductEntity product) {

        product.setAvailability(product.getQuantity() > 0);
    }

    // 1. Add product
    public ProductEntity addProduct(ProductEntity product) {

        validateProduct(product);

        updateAvailability(product);

        return dao.save(product);
    }

    // 2. Get all products
    public List<ProductEntity> getAllProducts() {
        return dao.findAll();
    }

    // 3. Get product by ID
    public ProductEntity getProductById(int id) {

        return dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // 4. Update product
    public ProductEntity updateProduct(int id, ProductEntity updatedProduct) {

        ProductEntity existingProduct = getProductById(id);

        validateProduct(updatedProduct);

        existingProduct.setProductName(updatedProduct.getProductName());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setBrand(updatedProduct.getBrand());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        existingProduct.setSupplierName(updatedProduct.getSupplierName());

        updateAvailability(existingProduct);

        return dao.save(existingProduct);
    }

    // 5. Delete product
    public String deleteProduct(int id) {

        ProductEntity product = getProductById(id);

        dao.deleteById(product.getId());

        return "Product deleted successfully";
    }

    // 6. Search by category
    public List<ProductEntity> getProductsByCategory(String category) {
        return dao.findByCategory(category);
    }

    // 7. Search by brand
    public List<ProductEntity> getProductsByBrand(String brand) {
        return dao.findByBrand(brand);
    }

    // 8. Find low-stock products
    public List<ProductEntity> getLowStockProducts(int quantity) {

        if (quantity < 0) {
            throw new RuntimeException("Quantity cannot be negative");
        }

        return dao.findLowStock(quantity);
    }

    // 9. Find available products
    public List<ProductEntity> getAvailableProducts() {
        return dao.findAvailableProducts();
    }
}
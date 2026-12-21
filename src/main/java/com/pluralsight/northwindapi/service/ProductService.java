package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProduct() {
        return productRepository.findAllWithCategory();
    }

    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }

    public Product addProduct(Product actor) {
        return productRepository.save(actor);
    }

    public boolean ProductExists(int id) {
        return productRepository.existsById(id);
    }

    public Product updateProduct(int id, Product product) {
        product.setProductId(id);
        return productRepository.save(product);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> getProductBySearch(String id) {
        return productRepository.findByProductNameContainingIgnoreCase(id);
    }

    public List<Product> getProductByCategory(int id) {
        return productRepository.findByCategoryId(id);
    }
}

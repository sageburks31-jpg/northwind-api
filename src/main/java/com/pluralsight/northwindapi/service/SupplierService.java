package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierRepository productRepository;

    public SupplierService(SupplierRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Supplier> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getProductById(@PathVariable Integer id) {
        var product = productRepository.findById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Supplier addProduct(Supplier product) {
        product.setSupplierID(productRepository.findAll().size() + 1);
        return productRepository.save(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Supplier changes) {
        ResponseEntity<Object> responseEntity = ResponseEntity.notFound().build();
        Optional<Supplier> product = productRepository.findById(id-1);
        if (product.isPresent()){
            product = Optional.ofNullable(changes);
            responseEntity = ResponseEntity.ok(product);
        }
        return responseEntity;
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        ResponseEntity<Void> responseEntity = ResponseEntity.notFound().build();
        if (productExists(id)) {
            productExists(id);
            responseEntity = ResponseEntity.noContent().build();
        }
        return responseEntity;
    }

    public boolean productExists(int id){
        return productRepository.existsById(id);
    }
}

package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class SupplierController {

    private final SupplierService productService;

    public SupplierController(SupplierService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getProductById(@PathVariable Integer id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public ResponseEntity<Supplier> addProduct(@RequestBody Supplier product) {
        Supplier savedProduct = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Supplier changes) {
        return productService.updateProduct(id, changes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        return productService.deleteProduct(id);
    }
}

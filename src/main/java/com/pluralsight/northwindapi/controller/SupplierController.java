package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.service.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return supplierService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getProductById(@PathVariable Integer id) {
        return supplierService.getProductById(id);
    }

    @PostMapping
    public ResponseEntity<Supplier> addProduct(@RequestBody Supplier product) {
        Supplier savedProduct = supplierService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Supplier changes) {
        return supplierService.updateProduct(id, changes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        return supplierService.deleteProduct(id);
    }
}

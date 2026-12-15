package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    @GetMapping
    public List<Supplier> getAllProducts() {
        return supplierRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getProductById(@PathVariable Integer id) {
        var product = supplierRepository.findById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Supplier addProduct(Supplier supplier) {
        supplier.setSupplierID(supplierRepository.findAll().size() + 1);
        return supplierRepository.save(supplier);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id, @RequestBody Supplier changes) {
        ResponseEntity<Object> responseEntity = ResponseEntity.notFound().build();
        Optional<Supplier> supplier = supplierRepository.findById(id-1);
        if (supplier.isPresent()){
            supplier = Optional.ofNullable(changes);
            responseEntity = ResponseEntity.ok(supplier);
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
        return supplierRepository.existsById(id);
    }
}

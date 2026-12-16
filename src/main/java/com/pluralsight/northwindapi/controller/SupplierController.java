package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.service.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
        supplierService.SupplierExists(1);
    }

    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable int id) {
        Optional<Supplier> supplier = supplierService.getSupplierById(id);
        return supplier.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Supplier> addSupplier(@RequestBody Supplier Supplier) {
        Supplier savedSupplier = supplierService.addSupplier(Supplier);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSupplier);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Supplier> updateSupplier(@PathVariable int id, @RequestBody Supplier actor) {
        if (!supplierService.SupplierExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Supplier updatedActor = supplierService.updateSupplier(id, actor);
        return ResponseEntity.ok(updatedActor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable int id) {
        if (!supplierService.SupplierExists(id)) {
            return ResponseEntity.notFound().build();
        }
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Supplier> getSupplierBySearch(@RequestParam String name) {
        return supplierService.getSupplierBySearch(name);
    }

    @GetMapping("/country={Country}")
    public List<Supplier> getSupplierByCountry(@RequestParam String Country) {
        return supplierService.getSupplierByCountry(Country);
    }
}

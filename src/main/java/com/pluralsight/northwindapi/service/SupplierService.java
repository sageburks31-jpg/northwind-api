package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.Supplier;
import com.pluralsight.northwindapi.repository.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Optional<Supplier> getSupplierById(int id) {
        return supplierRepository.findById(id);
    }

    public Supplier addSupplier(Supplier actor) {
        return supplierRepository.save(actor);
    }

    public boolean SupplierExists(int id) {
        return supplierRepository.existsById(id);
    }

    public Supplier updateSupplier(int id, Supplier supplier) {
        supplier.setSupplierID(id+1);
        return supplierRepository.save(supplier);
    }

    public void deleteSupplier(int id) {
        supplierRepository.deleteById(id);
    }

    public List<Supplier> getSupplierBySearch(String id) {
        return supplierRepository.findByCompanyNameContainingIgnoreCase(id);
    }

    public List<Supplier> getSupplierByCountry(String id) {
        return supplierRepository.findByCountryContainingIgnoreCase(id);
    }

}

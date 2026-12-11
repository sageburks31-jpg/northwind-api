package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.web.bind.annotation.*;
import java.math.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")

public class ProductController {

    List<Product> productList = new ArrayList<>();

    public ProductController() {
        productList.add(new Product(1, "Chai,", new BigDecimal("18.00")));
        productList.add(new Product(2, "Chang", new BigDecimal("19.00")));
        productList.add(new Product(3, "Aniseed Syrup", new BigDecimal("10.00")));
        productList.add(new Product(4, "Chef Anton's Cajun Seasoning", new BigDecimal("22.00")));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productList;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return productList.get(id-1);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        product.setProductId(productList.size()+1);
        productList.add(product);
        return getProductById(productList.size());
    }

//    @DeleteMapping
//    public Product DeleteProductById(@PathVariable int id){
//        productList.remove(id-1);
//        return getProductById(id);
//    }
}

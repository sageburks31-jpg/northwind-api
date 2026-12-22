package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.service.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/Orders")
public class OrderController {

    private final OrderService productService;

    public OrderController(OrderService productService) {
        this.productService = productService;
        productService.OrderExists(1);
    }

    @GetMapping
    public List<Order> getAllOrder() {
        return productService.getAllOrder();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable int id) {
        Optional<Order> product = productService.getOrderById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/{id}/Details")
    public ResponseEntity<OrderDetail> getOrderDetails(@PathVariable int id) {
        Optional<OrderDetail> product = productService.getOrderDetails(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Order> addOrder(@RequestBody Order product) {
        Order savedProduct = productService.addOrder(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable int id, @RequestBody Order actor) {
        if (!productService.OrderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Order updatedActor = productService.updateOrder(id, actor);
        return ResponseEntity.ok(updatedActor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable int id) {
        if (!productService.OrderExists(id)) {
            return ResponseEntity.notFound().build();
        }
        productService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/CustomerId")
    public List<Order> getOrderByCustomerId(@RequestParam String name) {
        return productService.getOrderByCustomerId(name);
    }

    @GetMapping("/EmployeeId/{categoryId}")
    public List<Order> getOrderByEmployeeId(@PathVariable int categoryId) {
        return productService.getOrderByEmployeeId(categoryId);
    }
}


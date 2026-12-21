package com.pluralsight.northwindapi.service;


import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.repository.OrderRepository;
import org.springframework.stereotype.*;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository productRepository) {
        this.orderRepository = productRepository;
    }

    public List<Order> getAllProduct() {
        return orderRepository.findAll();
    }

    public Optional<Order> getProductById(int id) {
        return orderRepository.findById(id);
    }

    public Order addProduct(Order actor) {
        return orderRepository.save(actor);
    }

    public boolean ProductExists(int id) {
        return orderRepository.existsById(id);
    }

    public Order updateProduct(int id, Order product) {
        product.setOrderID(id);
        return orderRepository.save(product);
    }

    public void deleteProduct(int id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getProductByCustomerId(String id) {
        return orderRepository.findByCustomerId(id);
    }

    public List<Order> getProductByEmployeeId(int id) {
        return orderRepository.findByEmployeeId(id);
    }
}

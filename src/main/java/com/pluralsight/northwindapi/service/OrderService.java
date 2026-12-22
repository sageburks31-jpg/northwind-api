package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.repository.*;
import org.springframework.stereotype.*;

import java.util.*;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public OrderService(OrderRepository orderRepository,OrderDetailRepository orderDetailRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    public Optional<OrderDetail> getOrderDetails(int orderId) {
        return orderDetailRepository.findById(orderId);
    }

    public List<Order> getAllOrder() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    public Order addOrder(Order actor) {
        return orderRepository.save(actor);
    }

    public boolean OrderExists(int id) {
        return orderRepository.existsById(id);
    }

    public Order updateOrder(int id, Order product) {
        product.setOrderID(id);
        return orderRepository.save(product);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrderByCustomerId(String id) {
        return orderRepository.findByCustomerId(id);
    }

    public List<Order> getOrderByEmployeeId(int id) {
        return orderRepository.findByEmployeeId(id);
    }
}

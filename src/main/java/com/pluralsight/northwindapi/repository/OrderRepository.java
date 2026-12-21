package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface OrderRepository  extends JpaRepository<Order, Integer> {

    List<Order> findByCustomerId(String customerId);

    List<Order> findByEmployeeId(int employeeId);

}

package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {


}

package com.pluralsight.northwindapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order details")
//@IdClass(OrderDetailId.class)
public class OrderDetail {

    @Id
    @Column(name = "OrderID")
    private Integer orderId;

    @Id
    @Column(name = "ProductID")
    private Integer productId;

}
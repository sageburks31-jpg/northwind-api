package com.pluralsight.northwindapi.model;

import jakarta.persistence.*;

import java.math.*;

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

    @Column(name = "UnitPrice")
    private BigDecimal UnitPrice;

    @Column(name = "Quantity")
    private Integer Quantity;

    public OrderDetail() {
    }

    public OrderDetail(Integer orderId, Integer productId, BigDecimal unitPrice, Integer quantity) {
        this.orderId = orderId;
        this.productId = productId;
        UnitPrice = unitPrice;
        Quantity = quantity;
    }

    public Integer getQuantity() {
        return Quantity;
    }

    public void setQuantity(Integer quantity) {
        Quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return UnitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        UnitPrice = unitPrice;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }
}
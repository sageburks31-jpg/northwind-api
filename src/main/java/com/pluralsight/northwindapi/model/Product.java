package com.pluralsight.northwindapi.model;

import java.math.*;

public class Product {
    private Integer productId;
    private String productName;
    private BigDecimal unitPrice;

    public Product() {
        this.productId = null;
        this.productName = "unknown 404";
        this.unitPrice = null;
    }
    public Product(Integer productId, String productName, BigDecimal unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
    }

    public Integer getProductId() {
        return productId;
    }
    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}

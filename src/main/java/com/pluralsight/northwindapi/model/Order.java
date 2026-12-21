package com.pluralsight.northwindapi.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
public class Order {

    //int
    @Id
    private Integer orderID;

    @Column(name = "EmployeeId")
    private Integer employeeId;

    @Column(name = "ShipName")
    private Integer shipName;

    @Column(name = "ShipAddress")
    private Integer shipAddress;

    @Column(name = "ShipCity")
    private Integer ShipCity;

    @Column(name = "ShipRegion")
    private Integer shipRegion;

    @Column(name = "ShipPostalCode")
    private Integer shipPostalCode;

    @Column(name = "ShipCountry")
    private Integer shipCountry;

    //str
    @Column(name = "CustomerId")
    private String customerId;

    @Column(name = "ShipVia")
    private String shipVia;

    //local date
    @Column(name = "OrderDate")
    private LocalDate orderDate;

    @Column(name = "RequiredDate")
    private LocalDate requiredDate;

    @Column(name = "ShippedDate")
    private LocalDate shippedDate;

    //big dec
    @Column(name = "Freight")
    private BigDecimal freight;

    public Order() {
    }
    public Order(Integer employeeID, Integer shipName, Integer shipAddress, Integer shipCity, Integer shipRegion, Integer shipPostalCode, Integer shipCountry, String customerID, String shipVia, LocalDate orderDate, LocalDate requiredDate, LocalDate shippedDate, BigDecimal freight) {
        this.employeeId = employeeID;
        this.shipName = shipName;
        this.shipAddress = shipAddress;
        ShipCity = shipCity;
        this.shipRegion = shipRegion;
        this.shipPostalCode = shipPostalCode;
        this.shipCountry = shipCountry;
        this.customerId = customerID;
        this.shipVia = shipVia;
        this.orderDate = orderDate;
        this.requiredDate = requiredDate;
        this.shippedDate = shippedDate;
        this.freight = freight;
    }

    public Integer getOrderID() {
        return orderID;
    }
    public void setOrderID(Integer orderID) {
        this.orderID = orderID;
    }

    public Integer getEmployeeID() {
        return employeeId;
    }
    public void setEmployeeID(Integer employeeID) {
        this.employeeId = employeeID;
    }

    public Integer getShipName() {
        return shipName;
    }
    public void setShipName(Integer shipName) {
        this.shipName = shipName;
    }

    public Integer getShipAddress() {
        return shipAddress;
    }
    public void setShipAddress(Integer shipAddress) {
        this.shipAddress = shipAddress;
    }

    public Integer getShipCity() {
        return ShipCity;
    }
    public void setShipCity(Integer shipCity) {
        ShipCity = shipCity;
    }

    public Integer getShipRegion() {
        return shipRegion;
    }
    public void setShipRegion(Integer shipRegion) {
        this.shipRegion = shipRegion;
    }

    public Integer getShipPostalCode() {
        return shipPostalCode;
    }
    public void setShipPostalCode(Integer shipPostalCode) {
        this.shipPostalCode = shipPostalCode;
    }

    public Integer getShipCountry() {
        return shipCountry;
    }
    public void setShipCountry(Integer shipCountry) {
        this.shipCountry = shipCountry;
    }

    public String getCustomerId() {
        return customerId;
    }
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getShipVia() {
        return shipVia;
    }
    public void setShipVia(String shipVia) {
        this.shipVia = shipVia;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }
    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public LocalDate getRequiredDate() {
        return requiredDate;
    }
    public void setRequiredDate(LocalDate requiredDate) {
        this.requiredDate = requiredDate;
    }

    public LocalDate getShippedDate() {
        return shippedDate;
    }
    public void setShippedDate(LocalDate shippedDate) {
        this.shippedDate = shippedDate;
    }

    public BigDecimal getFreight() {
        return freight;
    }
    public void setFreight(BigDecimal freight) {
        this.freight = freight;
    }

}

package com.pluralsight.northwindapi.model;

import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name = "orders")
public class Order {

    //int
    private Integer OrderID;
    private Integer EmployeeID;
    private Integer ShipName;
    private Integer ShipAddress;
    private Integer ShipCity;
    private Integer ShipRegion;
    private Integer ShipPostalCode;
    private Integer ShipCountry;

    //str
    private String CustomerID;
    private String ShipVia;

    //local date
    private LocalDate OrderDate;
    private LocalDate RequiredDate;
    private LocalDate ShippedDate;

    //big dec
    private BigDecimal Freight;
}

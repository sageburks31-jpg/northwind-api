package com.pluralsight.northwindapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "suppliers")

public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SupplierID")
    private Integer SupplierID = null;

    @Column(name = "CompanyName")
    private String CompanyName = "422 Unprocessable Entity";

    @Column(name = "ContactName")
    private String ContactName = null;

    @Column(name = "City")
    private String City = null;

    @Column(name = "Country")
    private String Country = null;

    @Column(name = "Phone")
    private String Phone = null;

    public Supplier() {
    }

    public Supplier(Integer supplierID, String companyName, String contactName, String city, String country, String phone) {
        SupplierID = supplierID;
        CompanyName = companyName;
        ContactName = contactName;
        City = city;
        Country = country;
        Phone = phone;
    }

    public Integer getSupplierID() {
        return SupplierID;
    }

    public void setSupplierID(Integer supplierID) {
        SupplierID = supplierID;
    }

    public String getCompanyName() {
        return CompanyName;
    }

    public void setCompanyName(String companyName) {
        CompanyName = companyName;
    }

    public String getContactName() {
        return ContactName;
    }

    public void setContactName(String contactName) {
        ContactName = contactName;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }
}

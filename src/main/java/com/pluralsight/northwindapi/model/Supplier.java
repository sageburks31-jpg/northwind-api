package com.pluralsight.northwindapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "suppliers")

public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SupplierID")
    private Integer supplierID;

    @Column(name = "CompanyName")
    private String companyName;

    @Column(name = "ContactName")
    private String contactName;

    @Column(name = "City")
    private String city;

    @Column(name = "Country")
    private String country;

    @Column(name = "Phone")
    private String phone;

    public Supplier() {
    }

    public Supplier( String companyName, String country) {
        this.supplierID = null;
        this.companyName = companyName;
        this.contactName = null;
        this.city = null;
        this.country = country;
        this.phone = null;
    }

    public Supplier(Integer supplierID, String companyName, String contactName, String city, String country, String phone) {
        this.supplierID = supplierID;
        this.companyName = companyName;
        this.contactName = contactName;
        this.city = city;
        this.country = country;
        this.phone = phone;
    }

    public Integer getSupplierID() {
        return supplierID;
    }

    public void setSupplierID(Integer supplierID) {
        this.supplierID = supplierID;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

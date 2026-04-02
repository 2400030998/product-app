package com.klef.productapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String os;
    private double price;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getOs() { return os; }
    public void setOs(String os) { this.os = os; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
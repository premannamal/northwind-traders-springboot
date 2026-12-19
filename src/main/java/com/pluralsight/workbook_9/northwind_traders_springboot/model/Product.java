package com.pluralsight.workbook_9.northwind_traders_springboot.model;

import jakarta.persistence.*;

import java.math.BigDecimal;


@Entity
@Table(name="products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long productId;
    private String name;
    private String category;
    private BigDecimal price;

    //Gettors and settors

    // Getter and Setter for productId
    public long getProductId() {
        return productId;
    }

    /* public void setProductId(long productId) {
        this.productId = productId;
    } */

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for category
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Getter and Setter for price
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}

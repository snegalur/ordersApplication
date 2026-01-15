package com.ordermanagement.orderManagementApp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STOCKS")
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer availableQuantity;

    @OneToOne
    @JoinColumn(name = "product_id", unique = true)
    private Products product;

    @Enumerated(EnumType.STRING) // store enum as string in DB
    private StockStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Integer availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public Products getProduct() {
        return product;
    }

    public void setProduct(Products product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Stock{" +
                "orderId=" + id +
                ", availableQuantity=" + availableQuantity +
                ", product=" + product +
                '}';
    }
}

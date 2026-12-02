package com.company.inventory_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true , nullable = false)
    private String skuCode;

    @Column(nullable = false)
    private Integer quantity;

    public Inventory() {
    }

    public Inventory(String skuCode, Integer quantity) {
        this.skuCode = skuCode;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void getSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public Integer getQuantity()
    {
            return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

}

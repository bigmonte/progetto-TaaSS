package com.microservices.packageservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "/packages/wellness")
public class Wellness {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String type;
    private Integer price;
    private String description;

    public Wellness(Integer id, String type, Integer price, String description) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.description = description;
    }

    public Wellness() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

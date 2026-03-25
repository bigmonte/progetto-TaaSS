package com.microservices.preferenceservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class WellnessDTO {
    private Integer id;
    @NotBlank
    private String type;
    @Positive
    private Integer price;
    private String description;

    public WellnessDTO() {}

    public WellnessDTO(Integer id, String type, Integer price, String description) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.description = description;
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

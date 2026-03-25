package com.microservices.packageservice.entity;

import jakarta.persistence.*;

import java.util.List;
@Entity
@Table(name = "hotel")
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String location;
    private Integer stars;
    private Integer price;
    @ElementCollection
    private List<String> roomType;

    public Hotel(Integer id, String name, String location, Integer stars, Integer price, List<String> roomType) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.stars = stars;
        this.price = price;
        this.roomType = roomType;
    }

    public Hotel() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getStars() {
        return stars;
    }

    public void setStars(Integer stars) {
        this.stars = stars;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public List<String> getRoomType() {
        return roomType;
    }

    public void setRoomType(List<String> roomType) {
        this.roomType = roomType;
    }
}

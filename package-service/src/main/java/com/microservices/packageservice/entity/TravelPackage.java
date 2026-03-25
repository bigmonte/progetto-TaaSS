package com.microservices.packageservice.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "travel_packages")
public class TravelPackage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer price;
    private String location;
    @ManyToOne
    private Hotel hotel;

    @ManyToOne
    private Travel travel;

    @ManyToMany
    private List<Wellness> wellness;

    public TravelPackage() {}

    public TravelPackage(Integer id, String name, Integer price, String location, Hotel hotel, Travel travel, List<Wellness> wellness) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.location = location;
        this.hotel = hotel;
        this.travel = travel;
        this.wellness = wellness;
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

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public Travel getTravel() {
        return travel;
    }

    public void setTravel(Travel travel) {
        this.travel = travel;
    }

    public List<Wellness> getWellness() {
        return wellness;
    }

    public void setWellness(List<Wellness> wellness) {
        this.wellness = wellness;
    }
}

package com.microservices.packageservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class TravelPackageDTO {
    private Integer id;
    private String name;
    @Positive
    private Integer price;
    private String location;
    private List<WellnessDTO> wellness;
    @Valid
    private HotelDTO hotel;
    @Valid
    private TravelDTO travel;

    public TravelPackageDTO() {}

    public TravelPackageDTO(Integer id, String name, Integer price, String location, List<WellnessDTO> wellness, HotelDTO hotel, TravelDTO travel) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.location = location;
        this.wellness = wellness;
        this.hotel = hotel;
        this.travel = travel;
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

    public List<WellnessDTO> getWellness() {
        return wellness;
    }

    public void setWellness(List<WellnessDTO> wellness) {
        this.wellness = wellness;
    }

    public HotelDTO getHotel() {
        return hotel;
    }

    public void setHotel(HotelDTO hotel) {
        this.hotel = hotel;
    }

    public TravelDTO getTravel() {
        return travel;
    }

    public void setTravel(TravelDTO travel) {
        this.travel = travel;
    }
}

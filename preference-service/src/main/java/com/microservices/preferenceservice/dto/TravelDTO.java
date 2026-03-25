package com.microservices.preferenceservice.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class TravelDTO {
    private Integer id;
    @NotBlank
    private String transport;
    @NotBlank
    private String departureFrom;
    @NotBlank
    private String arrivalTo;
    @Positive
    private Integer price;

    public TravelDTO() {}

    public TravelDTO(Integer id, String transport, String departureFrom, String arrivalTo, Integer price) {
        this.id = id;
        this.transport = transport;
        this.departureFrom = departureFrom;
        this.arrivalTo = arrivalTo;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTransport() {
        return transport;
    }

    public void setTransport(String transport) {
        this.transport = transport;
    }

    public String getDepartureFrom() {
        return departureFrom;
    }

    public void setDepartureFrom(String departureFrom) {
        this.departureFrom = departureFrom;
    }

    public String getArrivalTo() {
        return arrivalTo;
    }

    public void setArrivalTo(String arrivalTo) {
        this.arrivalTo = arrivalTo;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}

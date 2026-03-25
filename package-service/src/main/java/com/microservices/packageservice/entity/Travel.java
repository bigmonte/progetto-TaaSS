package com.microservices.packageservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "travel")
public class Travel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String transport;
    private String departureFrom;
    private String arrivalTo;
    private Integer price;

    public Travel(Integer id, String transport, String departureFrom, String arrivalTo, Integer price) {
        this.id = id;
        this.transport = transport;
        this.departureFrom = departureFrom;
        this.arrivalTo = arrivalTo;
        this.price = price;
    }

    public Travel() {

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

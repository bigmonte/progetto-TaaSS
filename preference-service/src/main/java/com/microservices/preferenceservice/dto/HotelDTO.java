package com.microservices.preferenceservice.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public class HotelDTO {
    private Integer id;
    @NotBlank(message = "Il nome è obbligatorio")
    private String name;
    @NotBlank(message = "La location è obbligatoria")
    private String location;
    @Min(value=1)
    @Max(value=5)
    private Integer stars;
    @Positive(message = "Il prezzo deve essere un numero positivo")
    private Integer price;
    @NotEmpty(message = "Devi inserire almeno un tipo di stanza")
    private List<String> roomType;

    public HotelDTO() {}

    public HotelDTO(Integer id, String name, String location, Integer stars, Integer price, List<String> roomType) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.stars = stars;
        this.price = price;
        this.roomType = roomType;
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

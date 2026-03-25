package com.microservices.packageservice.mapper;

import com.microservices.packageservice.dto.HotelDTO;
import com.microservices.packageservice.entity.Hotel;

public class HotelMapper {

    public static HotelDTO toDTO(Hotel hotel) {
        if (hotel == null) return null;

        return new HotelDTO(
                hotel.getId(),
                hotel.getName(),
                hotel.getLocation(),
                hotel.getStars(),
                hotel.getPrice(),
                hotel.getRoomType()
        );
    }
    public static Hotel toEntity(HotelDTO dto) {
        if (dto == null) return null;

        return new Hotel(
                dto.getId(),
                dto.getName(),
                dto.getLocation(),
                dto.getStars(),
                dto.getPrice(),
                dto.getRoomType()
        );
    }
}

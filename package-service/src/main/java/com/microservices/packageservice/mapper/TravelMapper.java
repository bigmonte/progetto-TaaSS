package com.microservices.packageservice.mapper;

import com.microservices.packageservice.dto.TravelDTO;
import com.microservices.packageservice.entity.Travel;

public class TravelMapper {

    public static TravelDTO toDTO(Travel travel) {
        if (travel == null) return null;

        return new TravelDTO(
                travel.getId(),
                travel.getTransport(),
                travel.getDepartureFrom(),
                travel.getArrivalTo(),
                travel.getPrice()
        );
    }
    public static Travel toEntity(TravelDTO dto) {
        if (dto == null) return null;

        return new Travel(
                dto.getId(),
                dto.getTransport(),
                dto.getDepartureFrom(),
                dto.getArrivalTo(),
                dto.getPrice()
        );
    }
}

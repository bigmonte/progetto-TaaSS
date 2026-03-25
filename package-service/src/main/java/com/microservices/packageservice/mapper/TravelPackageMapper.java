package com.microservices.packageservice.mapper;

import com.microservices.packageservice.dto.TravelPackageDTO;
import com.microservices.packageservice.entity.TravelPackage;

import java.util.stream.Collectors;

public class TravelPackageMapper {

    public static TravelPackageDTO toDTO(TravelPackage entity) {
        TravelPackageDTO dto = new TravelPackageDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setPrice(entity.getPrice());
        dto.setLocation(entity.getLocation());
        dto.setHotel(HotelMapper.toDTO(entity.getHotel()));
        dto.setTravel(TravelMapper.toDTO(entity.getTravel()));
        dto.setWellness(entity.getWellness()
                .stream()
                .map(WellnessMapper::toDTO)
                .toList());
        return dto;
    }

    public static TravelPackage toEntity(TravelPackageDTO dto) {
        TravelPackage entity = new TravelPackage();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setLocation(dto.getLocation());
        entity.setHotel(HotelMapper.toEntity(dto.getHotel()));
        entity.setTravel(TravelMapper.toEntity(dto.getTravel()));
        entity.setWellness(dto.getWellness()
                .stream()
                .map(WellnessMapper::toEntity)
                .toList());
        return entity;
    }
}

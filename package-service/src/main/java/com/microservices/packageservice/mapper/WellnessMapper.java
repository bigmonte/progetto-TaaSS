package com.microservices.packageservice.mapper;

import com.microservices.packageservice.dto.WellnessDTO;
import com.microservices.packageservice.entity.Wellness;

public class WellnessMapper {

    public static WellnessDTO toDTO(Wellness wellness) {
        if (wellness == null) return null;

        return new WellnessDTO(
                wellness.getId(),
                wellness.getType(),
                wellness.getPrice(),
                wellness.getDescription()
        );
    }
    public static Wellness toEntity(WellnessDTO dto) {
        if (dto == null) return null;

        return new Wellness(
                dto.getId(),
                dto.getType(),
                dto.getPrice(),
                dto.getDescription()
        );
    }
}

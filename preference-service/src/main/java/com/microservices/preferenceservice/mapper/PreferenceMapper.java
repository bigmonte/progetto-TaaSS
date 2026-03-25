package com.microservices.preferenceservice.mapper;

import com.microservices.preferenceservice.dto.PreferenceDTO;
import com.microservices.preferenceservice.entity.Preference;

public class PreferenceMapper {

    public static Preference toEntity(PreferenceDTO dto) {
        return new Preference(
                null,
                dto.getUserId(),
                dto.getRoomType(),
                dto.getAllergies(),
                dto.getWellnessNeeds(),
                dto.getNotes()
        );
    }

    public static PreferenceDTO toDTO(Preference entity) {
        return new PreferenceDTO(
                entity.getUserId(),
                entity.getRoomType(),
                entity.getAllergies(),
                entity.getWellnessNeeds(),
                entity.getNotes()
        );
    }
}

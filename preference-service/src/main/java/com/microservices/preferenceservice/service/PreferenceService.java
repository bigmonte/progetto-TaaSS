package com.microservices.preferenceservice.service;
import com.microservices.preferenceservice.dto.HotelDTO;
import com.microservices.preferenceservice.dto.PreferenceDTO;
import com.microservices.preferenceservice.dto.RecommendationResponse;
import com.microservices.preferenceservice.dto.WellnessDTO;

import java.util.List;

public interface PreferenceService {

    PreferenceDTO createPreference(PreferenceDTO dto);

    PreferenceDTO getByUserId(Integer userId);

    List<PreferenceDTO> getAllPreferences();

    PreferenceDTO updatePreference(Integer userId, PreferenceDTO dto);

    void deletePreference(Integer id);
    List<HotelDTO> getRecommendedHotels(Integer userId);
    List<WellnessDTO> getRecommendedWellness(Integer userId);
    RecommendationResponse getRecommendations(Integer userId);


}

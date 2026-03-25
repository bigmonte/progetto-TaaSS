package com.microservices.preferenceservice.dto;


import java.util.List;

public class RecommendationResponse {
    private PreferenceDTO preference;
    private List<HotelDTO> hotels;
    private List<WellnessDTO> wellness;

    public RecommendationResponse() {}

    public RecommendationResponse(PreferenceDTO preference, List<HotelDTO> hotels, List<WellnessDTO> wellness) {
        this.preference = preference;
        this.hotels = hotels;
        this.wellness = wellness;
    }

    public PreferenceDTO getPreference() {
        return preference;
    }

    public void setPreference(PreferenceDTO preference) {
        this.preference = preference;
    }

    public List<HotelDTO> getHotels() {
        return hotels;
    }

    public void setHotels(List<HotelDTO> hotels) {
        this.hotels = hotels;
    }

    public List<WellnessDTO> getWellness() {
        return wellness;
    }

    public void setWellness(List<WellnessDTO> wellness) {
        this.wellness = wellness;
    }
}

package com.microservices.preferenceservice.dto;

import java.util.List;

public class PreferenceDTO {

    private Integer userId;
    private String roomType;
    private List<String> allergies;
    private List<String> wellnessNeeds;
    private String notes;

    public PreferenceDTO() {}

    public PreferenceDTO(Integer userId, String roomType, List<String> allergies, List<String> wellnessNeeds, String notes) {
        this.userId = userId;
        this.roomType = roomType;
        this.allergies = allergies;
        this.wellnessNeeds = wellnessNeeds;
        this.notes = notes;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public List<String> getAllergies() {
        return allergies;
    }

    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }

    public List<String> getWellnessNeeds() {
        return wellnessNeeds;
    }

    public void setWellnessNeeds(List<String> wellnessNeeds) {
        this.wellnessNeeds = wellnessNeeds;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
}

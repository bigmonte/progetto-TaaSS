package com.microservices.preferenceservice.entity;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

@Entity
@Table(name = "preferences")
public class Preference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer userId;
    private String roomType;

    @ElementCollection
    @CollectionTable(name = "preference_allergies", joinColumns = @JoinColumn(name = "preference_id")) @Column(name = "allergy")
    private List<String> allergies;

    @ElementCollection
    @CollectionTable(name = "preference_wellness_needs", joinColumns = @JoinColumn(name = "preference_id")) @Column(name = "need")
    private List<String> wellnessNeeds;
    private String notes;

    public Preference(Integer id, Integer userId, String roomType, List<String> allergies, List<String> wellnessNeeds, String notes) {
        this.id = id;
        this.userId = userId;
        this.roomType = roomType;
        this.allergies = allergies;
        this.wellnessNeeds = wellnessNeeds;
        this.notes = notes;
    }

    public Preference() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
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
}

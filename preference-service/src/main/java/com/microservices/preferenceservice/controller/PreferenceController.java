package com.microservices.preferenceservice.controller;

import com.microservices.preferenceservice.dto.HotelDTO;
import com.microservices.preferenceservice.dto.PreferenceDTO;
import com.microservices.preferenceservice.dto.RecommendationResponse;
import com.microservices.preferenceservice.dto.WellnessDTO;
import com.microservices.preferenceservice.service.PreferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/preferences")
public class PreferenceController {

    private final PreferenceService service;

    public PreferenceController(PreferenceService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public PreferenceDTO createPreference(@RequestBody PreferenceDTO dto) {
        return service.createPreference(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<PreferenceDTO> getAllPreferences() {
        return service.getAllPreferences();
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{userId}")
    public PreferenceDTO getPreference(@PathVariable Integer userId) {
        return service.getByUserId(userId);
    }

    @PreAuthorize("hasRole('USER')")
    @PutMapping("/{userId}")
    public PreferenceDTO updatePreference(@PathVariable Integer userId,
                                          @RequestBody PreferenceDTO dto) {
        return service.updatePreference(userId, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePreference(@PathVariable Integer id) {
        service.deletePreference(id);
        return ResponseEntity.ok("Preferenza eliminata correttamente");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{userId}/recommended-hotels")
    public List<HotelDTO> getRecommendedHotels(@PathVariable Integer userId) {
        return service.getRecommendedHotels(userId);
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{userId}/recommended-wellness")
    public List<WellnessDTO> getRecommendedWellness(@PathVariable Integer userId) {
        return service.getRecommendedWellness(userId);
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{userId}/recommendations")
    public RecommendationResponse getRecommendations(@PathVariable Integer userId) {
        return service.getRecommendations(userId);
    }
}

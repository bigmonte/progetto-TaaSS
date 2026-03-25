package com.microservices.preferenceservice.service;

import com.microservices.preferenceservice.client.PackageClient;
import com.microservices.preferenceservice.dto.*;
import com.microservices.preferenceservice.entity.Preference;
import com.microservices.preferenceservice.mapper.PreferenceMapper;
import com.microservices.preferenceservice.repository.PreferenceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PreferenceServiceImpl implements PreferenceService {

    private final PreferenceRepository repository;
    private final PackageClient packageClient;

    public PreferenceServiceImpl(PreferenceRepository repository, PackageClient packageClient) {
        this.repository = repository;
        this.packageClient = packageClient;
    }

    @Override
    public PreferenceDTO createPreference(PreferenceDTO dto) {

        Preference preference = PreferenceMapper.toEntity(dto);
        Preference saved = repository.save(preference);
        return PreferenceMapper.toDTO(saved);
    }

    @Override
    public PreferenceDTO getByUserId(Integer userId) {
        return repository.findByUserId(userId)
                .map(PreferenceMapper::toDTO)
                .orElse(null);
    }

    @Override
    public List<PreferenceDTO> getAllPreferences() {
        return repository.findAll()
                .stream()
                .map(PreferenceMapper::toDTO)
                .toList();
    }

    @Override
    public PreferenceDTO updatePreference(Integer userId, PreferenceDTO dto) {
        Preference existing = repository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preference not found"));

        existing.setRoomType(dto.getRoomType());
        existing.setAllergies(dto.getAllergies());
        existing.setWellnessNeeds(dto.getWellnessNeeds());
        existing.setNotes(dto.getNotes());

        Preference updated = repository.save(existing);
        return PreferenceMapper.toDTO(updated);
    }

    @Override
    public void deletePreference(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<HotelDTO> getRecommendedHotels(Integer userId) {
        PreferenceDTO pref = getByUserId(userId);
        if (pref == null) {
            return List.of(); // nessuna preferenza salvata
        }

        return packageClient.getAllHotels().stream()
                .filter(hotel -> hotel.getRoomType().contains(pref.getRoomType()))
                .toList();
    }

    @Override
    public List<WellnessDTO> getRecommendedWellness(Integer userId) {
        PreferenceDTO pref = getByUserId(userId);
        if (pref == null) {
            return List.of(); // nessuna preferenza salvata
        }

        return packageClient.getAllWellness().stream()
                .filter(w -> pref.getWellnessNeeds() == null
                        || pref.getWellnessNeeds().isEmpty()
                        || pref.getWellnessNeeds().contains(w.getType()))
                .toList();
    }

    @Override
    public RecommendationResponse getRecommendations(Integer userId) {
        PreferenceDTO pref = getByUserId(userId);

        RecommendationResponse res = new RecommendationResponse();
        res.setPreference(pref);
        res.setHotels(getRecommendedHotels(userId));
        res.setWellness(getRecommendedWellness(userId));

        return res;
    }
}

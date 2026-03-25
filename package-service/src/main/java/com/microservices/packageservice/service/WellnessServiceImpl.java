package com.microservices.packageservice.service;

import com.microservices.packageservice.dto.WellnessDTO;
import com.microservices.packageservice.entity.Wellness;
import com.microservices.packageservice.mapper.WellnessMapper;
import com.microservices.packageservice.repository.WellnessRepository;
import com.microservices.packageservice.service.impl.WellnessService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WellnessServiceImpl implements WellnessService {

    private final WellnessRepository wellnessRepository;

    public WellnessServiceImpl(WellnessRepository wellnessRepository) {
        this.wellnessRepository = wellnessRepository;
    }

    @Override
    public WellnessDTO create(WellnessDTO dto) {
        Wellness wellness = new Wellness(
                null,
                dto.getType(),
                dto.getPrice(),
                dto.getDescription()
        );

        Wellness saved = wellnessRepository.save(wellness);
        return WellnessMapper.toDTO(saved);
    }

    @Override
    public WellnessDTO getById(Integer id) {
        Wellness wellness = wellnessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wellness non trovato"));

        return WellnessMapper.toDTO(wellness);
    }

    @Override
    public List<WellnessDTO> getAll() {
        return wellnessRepository.findAll()
                .stream()
                .map(WellnessMapper::toDTO)
                .toList();
    }

    @Override
    public WellnessDTO update(Integer id, WellnessDTO dto) {
        Wellness wellness = wellnessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wellness non trovato"));

        wellness.setType(dto.getType());
        wellness.setPrice(dto.getPrice());
        wellness.setDescription(dto.getDescription());

        wellnessRepository.save(wellness);

        return WellnessMapper.toDTO(wellness);
    }

    @Override
    public void delete(Integer id) {
        if (!wellnessRepository.existsById(id)) {
            throw new RuntimeException("Wellness non trovato");
        }
        wellnessRepository.deleteById(id);
    }
}

package com.microservices.packageservice.service;

import com.microservices.packageservice.dto.TravelPackageDTO;
import com.microservices.packageservice.entity.TravelPackage;
import com.microservices.packageservice.mapper.HotelMapper;
import com.microservices.packageservice.mapper.TravelMapper;
import com.microservices.packageservice.mapper.TravelPackageMapper;
import com.microservices.packageservice.mapper.WellnessMapper;
import com.microservices.packageservice.repository.TravelPackageRepository;
import com.microservices.packageservice.service.impl.TravelPackageService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TravelPackageServiceImpl implements TravelPackageService {

    private final TravelPackageRepository repository;

    public TravelPackageServiceImpl(TravelPackageRepository repository) {
        this.repository = repository;
    }

    @Override
    public TravelPackageDTO create(TravelPackageDTO dto) {
        TravelPackage entity = TravelPackageMapper.toEntity(dto);
        TravelPackage saved = repository.save(entity);
        return TravelPackageMapper.toDTO(saved);
    }

    @Override
    public TravelPackageDTO getById(Integer id) {
        TravelPackage entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pacchetto non trovato"));
        return TravelPackageMapper.toDTO(entity);
    }

    @Override
    public List<TravelPackageDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(TravelPackageMapper::toDTO)
                .toList();
    }

    @Override
    public TravelPackageDTO update(Integer id, TravelPackageDTO dto) {
        TravelPackage entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pacchetto non trovato"));

        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setLocation(dto.getLocation());
        entity.setHotel(HotelMapper.toEntity(dto.getHotel()));
        entity.setTravel(TravelMapper.toEntity(dto.getTravel()));
        entity.setWellness(dto.getWellness()
                .stream()
                .map(WellnessMapper::toEntity)
                .toList());

        TravelPackage updated = repository.save(entity);
        return TravelPackageMapper.toDTO(updated);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}

package com.microservices.packageservice.service;

import com.microservices.packageservice.dto.TravelDTO;
import com.microservices.packageservice.entity.Travel;
import com.microservices.packageservice.mapper.TravelMapper;
import com.microservices.packageservice.repository.TravelRepository;
import com.microservices.packageservice.service.impl.TravelService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TravelServiceImpl implements TravelService {

    private final TravelRepository travelRepository;

    public TravelServiceImpl(TravelRepository travelRepository) {
        this.travelRepository = travelRepository;
    }

    @Override
    public TravelDTO create(TravelDTO dto) {
        Travel travel = new Travel(
                null,
                dto.getTransport(),
                dto.getDepartureFrom(),
                dto.getArrivalTo(),
                dto.getPrice()
        );

        travelRepository.save(travel);
        return TravelMapper.toDTO(travel);
    }

    @Override
    public TravelDTO getById(Integer id) {
        Travel travel = travelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Travel non trovato"));

        return TravelMapper.toDTO(travel);
    }

    @Override
    public List<TravelDTO> getAll() {
        return travelRepository.findAll()
                .stream()
                .map(TravelMapper::toDTO)
                .toList();
    }

    @Override
    public TravelDTO update(Integer id, TravelDTO dto) {
        Travel travel = travelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Travel non trovato"));

        travel.setTransport(dto.getTransport());
        travel.setDepartureFrom(dto.getDepartureFrom());
        travel.setArrivalTo(dto.getArrivalTo());
        travel.setPrice(dto.getPrice());

        travelRepository.save(travel);

        return TravelMapper.toDTO(travel);
    }

    @Override
    public void delete(Integer id) {
        if (!travelRepository.existsById(id)) {
            throw new RuntimeException("Travel non trovato");
        }
        travelRepository.deleteById(id);
    }
}

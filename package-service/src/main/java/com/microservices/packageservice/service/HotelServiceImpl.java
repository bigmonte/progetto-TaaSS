package com.microservices.packageservice.service;

import com.microservices.packageservice.dto.HotelDTO;
import com.microservices.packageservice.entity.Hotel;
import com.microservices.packageservice.mapper.HotelMapper;
import com.microservices.packageservice.repository.HotelRepository;
import com.microservices.packageservice.service.impl.HotelService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    public HotelServiceImpl(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Override
    public HotelDTO create(HotelDTO dto) {
        Hotel hotel = new Hotel(
                null,
                dto.getName(),
                dto.getLocation(),
                dto.getStars(),
                dto.getPrice(),
                dto.getRoomType()
        );

        hotelRepository.save(hotel);
        return HotelMapper.toDTO(hotel);
    }

    @Override
    public HotelDTO getById(Integer id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel non trovato"));

        return HotelMapper.toDTO(hotel);
    }

    @Override
    public List<HotelDTO> getAll() {
        return hotelRepository.findAll()
                .stream()
                .map(HotelMapper::toDTO)
                .toList();
    }


    @Override
    public HotelDTO update(Integer id, HotelDTO dto) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel non trovato"));

        hotel.setName(dto.getName());
        hotel.setLocation(dto.getLocation());
        hotel.setStars(dto.getStars());
        hotel.setPrice(dto.getPrice());
        hotel.setRoomType(dto.getRoomType());

        hotelRepository.save(hotel);

        return HotelMapper.toDTO(hotel);
    }

    @Override
    public void delete(Integer id) {
        if (!hotelRepository.existsById(id)) {
            throw new RuntimeException("Hotel non trovato");
        }
        hotelRepository.deleteById(id);
    }
}

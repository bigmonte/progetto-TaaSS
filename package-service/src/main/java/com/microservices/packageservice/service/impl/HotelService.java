package com.microservices.packageservice.service.impl;

import com.microservices.packageservice.dto.HotelDTO;
import java.util.List;


public interface HotelService {

    HotelDTO create(HotelDTO dto);

    HotelDTO getById(Integer id);

    List<HotelDTO> getAll();

    HotelDTO update(Integer id, HotelDTO dto);

    void delete(Integer id);
}

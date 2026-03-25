package com.microservices.packageservice.service.impl;

import com.microservices.packageservice.dto.TravelDTO;
import java.util.List;

public interface TravelService {

    TravelDTO create(TravelDTO dto);

    TravelDTO getById(Integer id);

    List<TravelDTO> getAll();

    TravelDTO update(Integer id, TravelDTO dto);

    void delete(Integer id);
}

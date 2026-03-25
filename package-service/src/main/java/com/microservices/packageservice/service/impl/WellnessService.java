package com.microservices.packageservice.service.impl;

import com.microservices.packageservice.dto.WellnessDTO;
import java.util.List;

public interface WellnessService {

    WellnessDTO create(WellnessDTO dto);

    WellnessDTO getById(Integer id);

    List<WellnessDTO> getAll();

    WellnessDTO update(Integer id, WellnessDTO dto);

    void delete(Integer id);
}

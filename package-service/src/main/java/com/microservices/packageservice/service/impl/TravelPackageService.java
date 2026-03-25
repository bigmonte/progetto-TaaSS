package com.microservices.packageservice.service.impl;

import com.microservices.packageservice.dto.TravelPackageDTO;
import java.util.List;

public interface TravelPackageService {

    TravelPackageDTO create(TravelPackageDTO dto);

    TravelPackageDTO getById(Integer id);

    List<TravelPackageDTO> getAll();

    TravelPackageDTO update(Integer id, TravelPackageDTO dto);

    void delete(Integer id);

}

package com.microservices.packageservice.controller;

import com.microservices.packageservice.dto.TravelPackageDTO;
import com.microservices.packageservice.exception.SuccessException;
import com.microservices.packageservice.response.APIResponse;
import com.microservices.packageservice.service.impl.TravelPackageService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/package")
public class TravelPackageController {
    private final TravelPackageService travelPackageService;

    public TravelPackageController(TravelPackageService travelPackageService) { this.travelPackageService = travelPackageService; }

    @PostMapping
    public APIResponse create(@Valid @RequestBody TravelPackageDTO dto) {
        travelPackageService.create(dto);
        throw new SuccessException("Pacchetto creato correttamente");
    }


    @GetMapping("/{id}")
    public TravelPackageDTO getById(@PathVariable Integer id) {
        return travelPackageService.getById(id);
    }

    @GetMapping
    public List<TravelPackageDTO> getAll() {
        return travelPackageService.getAll();
    }

    @PutMapping("/{id}")
    public TravelPackageDTO update(@PathVariable Integer id, @Valid @RequestBody TravelPackageDTO dto) {
        return travelPackageService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public APIResponse delete(@PathVariable Integer id) {
        travelPackageService.delete(id);
        throw new SuccessException("Pacchetto eliminato correttamente");
    }
}

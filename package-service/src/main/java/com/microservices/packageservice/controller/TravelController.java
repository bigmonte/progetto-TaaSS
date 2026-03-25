package com.microservices.packageservice.controller;

import com.microservices.packageservice.dto.TravelDTO;
import com.microservices.packageservice.service.impl.TravelService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages/travel")
public class TravelController {
    private final TravelService travelService;

    public TravelController(TravelService travelService) {
        this.travelService = travelService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public TravelDTO create(@Valid @RequestBody TravelDTO dto) {
        return travelService.create(dto);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public TravelDTO getById(@PathVariable Integer id) {
        return travelService.getById(id);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public List<TravelDTO> getAll() {
        return travelService.getAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public TravelDTO update(@PathVariable Integer id, @Valid @RequestBody TravelDTO dto) {
        return travelService.update(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        travelService.delete(id);
    }
}

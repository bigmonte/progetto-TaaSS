package com.microservices.packageservice.controller;

import com.microservices.packageservice.dto.WellnessDTO;
import com.microservices.packageservice.service.impl.WellnessService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages/wellness")
public class WellnessController {

    private final WellnessService wellnessService;

    public WellnessController(WellnessService wellnessService) {
        this.wellnessService = wellnessService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public WellnessDTO create(@Valid @RequestBody WellnessDTO dto) {
        return wellnessService.create(dto);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public WellnessDTO getById(@PathVariable Integer id) {
        return wellnessService.getById(id);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public List<WellnessDTO> getAll() {
        return wellnessService.getAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public WellnessDTO update(@PathVariable Integer id, @Valid @RequestBody WellnessDTO dto) {
        return wellnessService.update(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        wellnessService.delete(id);
    }
}

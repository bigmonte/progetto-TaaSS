package com.microservices.packageservice.controller;

import com.microservices.packageservice.dto.HotelDTO;
import com.microservices.packageservice.service.impl.HotelService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages/hotel")
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public HotelDTO create(@Valid @RequestBody HotelDTO dto) {
        return hotelService.create(dto);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public HotelDTO getById(@PathVariable Integer id) {
        return hotelService.getById(id);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public List<HotelDTO> getAll() {
        return hotelService.getAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public HotelDTO update(@PathVariable Integer id, @Valid @RequestBody HotelDTO dto) {
        return hotelService.update(id, dto);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        hotelService.delete(id);
    }
}

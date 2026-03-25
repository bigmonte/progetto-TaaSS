package com.microservices.preferenceservice.client;

import com.microservices.preferenceservice.config.FeignConfig;
import com.microservices.preferenceservice.dto.HotelDTO;
import com.microservices.preferenceservice.dto.TravelDTO;
import com.microservices.preferenceservice.dto.WellnessDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "package-service", url = "${services.package.url}", configuration = FeignConfig.class)
public interface PackageClient {

    @GetMapping("/hotel")
    List<HotelDTO> getAllHotels();

    @GetMapping("/travel")
    List<TravelDTO> getAllTravels();

    @GetMapping("/wellness")
    List<WellnessDTO> getAllWellness();

    @GetMapping("/hotels/{id}")
    HotelDTO getHotelById(@PathVariable("id") Integer id);

    @GetMapping("/travels/{id}")
    TravelDTO getTravelById(@PathVariable("id") Integer id);

    @GetMapping("/wellness/{id}")
    WellnessDTO getWellnessById(@PathVariable("id") Integer id);
}

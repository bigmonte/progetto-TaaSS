package com.microservices.packageservice.repository;

import com.microservices.packageservice.entity.Travel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelRepository extends JpaRepository<Travel, Integer> {
}

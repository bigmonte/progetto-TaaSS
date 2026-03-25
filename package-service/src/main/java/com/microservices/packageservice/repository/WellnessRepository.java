package com.microservices.packageservice.repository;

import com.microservices.packageservice.entity.Wellness;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WellnessRepository extends JpaRepository<Wellness, Integer> {
}

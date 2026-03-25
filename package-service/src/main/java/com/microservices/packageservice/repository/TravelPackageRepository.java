package com.microservices.packageservice.repository;

import com.microservices.packageservice.entity.TravelPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelPackageRepository extends JpaRepository<TravelPackage, Integer> {
}

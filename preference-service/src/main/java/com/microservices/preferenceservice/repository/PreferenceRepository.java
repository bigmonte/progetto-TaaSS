package com.microservices.preferenceservice.repository;


import com.microservices.preferenceservice.entity.Preference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PreferenceRepository extends JpaRepository<Preference, Integer> {
    Optional<Preference> findByUserId(Integer userId);
}


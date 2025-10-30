package com.example.airport_management.repository;

import com.example.airport_management.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}

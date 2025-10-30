package com.example.airport_management.service;

import com.example.airport_management.model.City;
import com.example.airport_management.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CityService {

    @Autowired
    private CityRepository cityRepository;

    // Fetch all cities
    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    // Save a new city
    public City saveCity(City city) {
        return cityRepository.save(city);
    }
}

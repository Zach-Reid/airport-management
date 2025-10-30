package com.example.airport_management.service;

import com.example.airport_management.model.Airport;
import com.example.airport_management.repository.AirportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AirportService {

    @Autowired
    private AirportRepository airportRepository;

    // Fetch all airports
    public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }

    // Save a new airport
    public Airport saveAirport(Airport airport) {
        return airportRepository.save(airport);
    }
}

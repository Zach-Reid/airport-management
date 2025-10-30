package com.example.airport_management.controller;

import com.example.airport_management.model.Airport;
import com.example.airport_management.model.Passenger;
import com.example.airport_management.model.Aircraft;
import com.example.airport_management.model.City;
import com.example.airport_management.service.AirportService;
import com.example.airport_management.service.PassengerService;
import com.example.airport_management.service.AircraftService;
import com.example.airport_management.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AirportManagementController {

    @Autowired
    private AirportService airportService;

    @Autowired
    private PassengerService passengerService;

    @Autowired
    private AircraftService aircraftService;

    @Autowired
    private CityService cityService;

    // Fetch all airports
    @GetMapping("/airports")
    public List<Airport> getAirports() {
        return airportService.getAllAirports();
    }

    // Save a new airport
    @PostMapping("/airports")
    public Airport createAirport(@RequestBody Airport airport) {
        return airportService.saveAirport(airport);
    }

    // Fetch all passengers
    @GetMapping("/passengers")
    public List<Passenger> getPassengers() {
        return passengerService.getAllPassengers();
    }

    // Save a new passenger
    @PostMapping("/passengers")
    public Passenger createPassenger(@RequestBody Passenger passenger) {
        return passengerService.savePassenger(passenger);
    }

    // Fetch all aircraft
    @GetMapping("/aircrafts")
    public List<Aircraft> getAircrafts() {
        return aircraftService.getAllAircrafts();
    }

    // Save a new aircraft
    @PostMapping("/aircrafts")
    public Aircraft createAircraft(@RequestBody Aircraft aircraft) {
        return aircraftService.saveAircraft(aircraft);
    }

    // Fetch all cities
    @GetMapping("/cities")
    public List<City> getCities() {
        return cityService.getAllCities();
    }

    // Save a new city
    @PostMapping("/cities")
    public City createCity(@RequestBody City city) {
        return cityService.saveCity(city);
    }
}

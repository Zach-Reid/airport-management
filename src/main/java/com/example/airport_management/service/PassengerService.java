package com.example.airport_management.service;

import com.example.airport_management.model.Passenger;
import com.example.airport_management.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PassengerService {

    @Autowired
    private PassengerRepository passengerRepository;

    // Fetch all passengers
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    // Save a new passenger
    public Passenger savePassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }
}

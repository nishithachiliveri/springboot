package com.tcs.skyLink.services;

import com.tcs.skyLink.entities.Flight;
import com.tcs.skyLink.repositories.FlightRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public Flight addFlight(Flight flight) {
        return flightRepository.save(flight);
    }
    
    public List<Flight> searchFlights(String source, String destination, LocalDate travelDate) {
        return flightRepository.findBySourceAndDestinationAndTravelDate(source, destination, travelDate);
    }

    public Flight updateFlight(Long id, Flight flight) {
        // Fetch the existing flight from the database by ID
        Optional<Flight> existingFlightOptional = flightRepository.findById(id);

        // If the flight with the given ID is found, update it
        if (existingFlightOptional.isPresent()) {
            Flight existingFlight = existingFlightOptional.get();
            
            // Update the flight fields with new values from the 'flight' object
            existingFlight.setFlightNumber(flight.getFlightNumber());
            existingFlight.setAirline(flight.getAirline());
            existingFlight.setSource(flight.getSource());
            existingFlight.setDestination(flight.getDestination());
            existingFlight.setDepartureTime(flight.getDepartureTime());
            existingFlight.setArrivalTime(flight.getArrivalTime());
            existingFlight.setTotalSeats(flight.getTotalSeats());
            existingFlight.setAvailableSeats(flight.getAvailableSeats());
            existingFlight.setFare(flight.getFare());
            existingFlight.setEnabled(flight.isEnabled());
            existingFlight.setTravelDate(flight.getTravelDate());  // Updating travel date

            // Save the updated flight back to the database
            return flightRepository.save(existingFlight);
        } else {
            // If the flight does not exist, throw an exception or return null
            throw new RuntimeException("Flight not found with ID: " + id);
        }
    }

    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);
    }

    public Iterable<Flight> getAllFlights() {
        return flightRepository.findAll();
    }
}

package com.tcs.skyLink.controllers;

import com.tcs.skyLink.entities.Flight;
import com.tcs.skyLink.services.FlightService;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {
        return flightService.addFlight(flight);
    }
    
    @GetMapping("/search")
    public List<Flight> searchFlights(@RequestParam String source,
                                      @RequestParam String destination,
                                      @RequestParam String travelDate) {
        // Convert the travelDate string to LocalDate
        LocalDate date = LocalDate.parse(travelDate);
        return flightService.searchFlights(source, destination, date);
    }

    @PutMapping("/{id}")
    public Flight updateFlight(@PathVariable Long id, @RequestBody Flight flight) {
        return flightService.updateFlight(id, flight);
    }

    @DeleteMapping("/{id}")
    public void deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
    }

    @GetMapping
    public Iterable<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }
}

package com.tcs.skyLink.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.skyLink.entities.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
	 List<Flight> findBySourceAndDestinationAndTravelDate(String source, String destination, LocalDate travelDate);
}

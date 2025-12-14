package com.tcs.skyLink.controllers;

import com.tcs.skyLink.entities.Booking;
import com.tcs.skyLink.entities.Passenger;
import com.tcs.skyLink.services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestParam Long userId,
                                                @RequestParam Long flightId,
                                                @RequestParam int seatsBooked,
                                                @RequestBody List<Passenger> passengers) {
        try {
            Booking booking = bookingService.createBooking(userId, flightId, seatsBooked, passengers);
            return ResponseEntity.status(201).body(booking); // Return created booking
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null); // Handle error, e.g., invalid flight, user, or not enough seats
        }
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long bookingId) {
        try {
            Booking booking = bookingService.getBookingById(bookingId);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // Booking not found
        }
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long bookingId) {
        try {
            bookingService.cancelBooking(bookingId);
            return ResponseEntity.noContent().build(); // No content to return after successful cancellation
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // Booking not found
        }
    }
}

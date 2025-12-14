package com.tcs.skyLink.services;

import com.tcs.skyLink.entities.Booking;
import com.tcs.skyLink.entities.Flight;
import com.tcs.skyLink.entities.Passenger;
import com.tcs.skyLink.entities.User;
import com.tcs.skyLink.repositories.BookingRepository;
import com.tcs.skyLink.repositories.FlightRepository;
import com.tcs.skyLink.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    // Create booking for a flight
    public Booking createBooking(Long userId, Long flightId, int seatsBooked, List<Passenger> passengers) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Flight> flightOpt = flightRepository.findById(flightId);

        if (userOpt.isEmpty() || flightOpt.isEmpty()) {
            throw new RuntimeException("User or Flight not found");
        }

        Flight flight = flightOpt.get();

        if (flight.getAvailableSeats() < seatsBooked) {
            throw new RuntimeException("Not enough available seats");
        }

        // Lock the seats by reducing available seats
        flight.setAvailableSeats(flight.getAvailableSeats() - seatsBooked);
        flightRepository.save(flight);

        // Create a new booking
        Booking booking = new Booking();
        booking.setUser(userOpt.get());
        booking.setFlight(flight);
        booking.setPassengers(passengers);
        booking.setSeatsBooked(seatsBooked);
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        booking.setBookingId(generateBookingId());

        return bookingRepository.save(booking);
    }

    // View booking details by bookingId
    public Booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    // Cancel booking and release the seats
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Mark the booking as canceled
        booking.setStatus(Booking.BookingStatus.CANCELLED);

        // Release the booked seats
        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + booking.getSeatsBooked());
        flightRepository.save(flight);

        bookingRepository.save(booking);
    }

    // Generate a unique Booking ID
    private String generateBookingId() {
        return "PNR-" + System.currentTimeMillis();
    }
}

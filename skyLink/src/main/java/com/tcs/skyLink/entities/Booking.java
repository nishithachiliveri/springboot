package com.tcs.skyLink.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Booking {
	public enum BookingStatus {
	    PENDING, CONFIRMED, CANCELLED
	}

    @Id @GeneratedValue
    private Long id;

    @Column(unique = true)
    private String bookingId; // PNR

    @ManyToOne
    private User user;

    @ManyToOne
    private Flight flight;

    private int seatsBooked;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Passenger> passengers;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Flight getFlight() {
		return flight;
	}

	public void setFlight(Flight flight) {
		this.flight = flight;
	}

	public int getSeatsBooked() {
		return seatsBooked;
	}

	public void setSeatsBooked(int seatsBooked) {
		this.seatsBooked = seatsBooked;
	}

	public BookingStatus getStatus() {
		return status;
	}

	public void setStatus(BookingStatus status) {
		this.status = status;
	}

	public List<Passenger> getPassengers() {
		return passengers;
	}

	public void setPassengers(List<Passenger> passengers) {
		this.passengers = passengers;
	}
    
}

package com.myp.repo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Bookedseat {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer bookedseatId;
	@Column(nullable = false)
	private Double price;
	
	//relationship with booking 
	@ManyToOne
	@JoinColumn(name="booking_id")
	private Booking booking;
	
	//relationship with seat
	@ManyToOne
	@JoinColumn(name="seat_id")
	private Seat seat;
}

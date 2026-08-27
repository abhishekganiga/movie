package com.myp.repo.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
@Entity
@Data
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer bookingId;
	@Column(nullable = false)
	private LocalDate bookingDate;
	@Column(nullable = false)
	private Double totalAmount;
	
	private String bookingStatus;
	
	//relationship with customer
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;
	
	//relationship with seat through booked seat
	@OneToMany(mappedBy ="booking")
	private List<Bookedseat> bookedseat;
	
	//relationship with show
	@ManyToOne
	@JoinColumn(name="show_id")
	private Show show;

}

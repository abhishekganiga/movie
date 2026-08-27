package com.myp.repo.entity;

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
public class Seat {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer seatId;
	@Column(nullable = false,unique = false)
	private String seatNumber;
	@Column(nullable = false)
	private String seatType;
	
	//relationship with booking through bookedid
	@OneToMany(mappedBy = "seat")
	private List<Bookedseat> bookedseat;
	
	//relationship with screen
	@ManyToOne
	@JoinColumn(name="screen_id")
	private Screen screen;
	
	

}

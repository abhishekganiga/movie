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
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="movie_show")
public class Show  {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer showId;
	@Column(nullable = false)
	private LocalDate showDate;
	@Column(nullable=false)
	private LocalDate time;
	@Column(nullable = false)
	private Double ticketPrice; 
	
	//relationship with booking 
	@OneToMany(mappedBy = "show")
	private List<Booking> booking;
	
	//relation ship with movie
	@ManyToOne
	@JoinColumn(name="movie_id")
	private Movie movie;
	
	//relationship with screen
	@ManyToOne
	@JoinColumn(name="screen_id")
	private Screen screen;

}

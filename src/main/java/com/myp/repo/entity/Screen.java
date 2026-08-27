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
public class Screen {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer screenId;
	@Column(nullable = false)
	private String screenName;
	@Column(nullable = false)
	private Integer capacity;
	
	//relationship with show
	@OneToMany(mappedBy = "screen")
	private List<Show> show;
	
	//relation ship with theathre 
	@ManyToOne
	@JoinColumn(name="theathre_id")
	private Theathre theathre;
	
	//relationship with seat 
	@OneToMany(mappedBy = "screen")
	private List<Seat> seat;
	
	
	

}

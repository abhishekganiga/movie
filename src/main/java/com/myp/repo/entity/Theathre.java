package com.myp.repo.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Theathre {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer theathreId;
	@Column(nullable = false)
	private String theathreName;
	@Column(nullable=false)
	private String city;
	@Column(nullable=false)
	private String address;
	
	//relation ship with screen
	@OneToMany(mappedBy = "theathre")
	private List<Screen> screen;
	

}

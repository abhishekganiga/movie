package com.myp.repo.entity;

import java.time.LocalDate;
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
public class Movie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer movieId;
	@Column(nullable = false)
	private String title;
	@Column(nullable = false)
	private String language;
	@Column(nullable = false)
	private String genre;
	@Column(nullable=false)
	private String duration;
	private String rating;
	@Column(nullable = false)
	private LocalDate relesaeDate;
	
	//relationship with show
	@OneToMany(mappedBy = "movie")
	private List<Show> show;
	
	

}

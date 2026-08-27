package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Movie;

public interface MovieService {
	
	Movie addmovie(Movie movie);
	
	Movie updatemovie(Movie movie);
	
	void deletemovie(Integer movieId);
	
	Movie findmoviebyId(Integer movieId);
	
	List<Movie> findallmovie();

}

package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.MovieRepository;
import com.myp.repo.entity.Movie;
import com.myp.service.MovieService;
@Service
public class MovieServiceimpl implements MovieService {
	@Autowired
	private MovieRepository movierepo;

	@Override
	public Movie addmovie(Movie movie) {
		
		return movierepo.save(movie);
	}

	@Override
	public Movie updatemovie(Movie movie) {
		// TODO Auto-generated method stub
		return movierepo.save(movie);
	}

	@Override
	public void deletemovie(Integer movieId) {
		 movierepo.deleteById(movieId);
		
	}

	@Override
	public Movie findmoviebyId(Integer movieId) {
		// TODO Auto-generated method stub
		return movierepo.findById(movieId).orElse(null);
	}

	@Override
	public List<Movie> findallmovie() {
		// TODO Auto-generated method stub
		return movierepo.findAll();
	}

}

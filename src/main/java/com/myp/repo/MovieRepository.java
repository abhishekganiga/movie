package com.myp.repo;

import org.springframework.data.jpa.repository.JpaRepository;


import com.myp.repo.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer>{

}

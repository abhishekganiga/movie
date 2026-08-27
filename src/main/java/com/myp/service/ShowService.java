package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Show;

public interface ShowService {
	
	Show addshow(Show show);
	
	Show update(Show show);
	
	void deleteshowbyid(Integer showId);
	
	Show findbyshowid(Integer showId);
	
	 List<Show> findallshow();

}

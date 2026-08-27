package com.myp.service;

import java.util.List;


import com.myp.repo.entity.Seat;

public interface SeatService {
	
Seat addseat(Seat seat);
	
	Seat upateseat(Seat seat);
	
	void deleteseat(Integer seatId);
	
	Seat findseatbyid(Integer seatId);
	
	List<Seat>findallscreen();

}

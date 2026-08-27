package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Booking;

public interface BookingService {
	
	
	Booking addbooking(Booking booking);
	
	Booking updatebooking(Booking booking);
	
	void deletebooking(Integer bookingId);
	
	Booking findbookingbyid(Integer bookingId);
	
	List<Booking> findallbooking();
	
	

}

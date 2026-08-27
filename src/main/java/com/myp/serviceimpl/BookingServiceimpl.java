package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.BookingRepository;
import com.myp.repo.entity.Booking;
import com.myp.service.BookingService;
@Service
public class BookingServiceimpl implements BookingService {
	@Autowired
	private BookingRepository bookingrepo;

	@Override
	public Booking addbooking(Booking booking) {
		
		return  bookingrepo.save(booking);
	}

	@Override
	public Booking updatebooking(Booking booking) {
		
		return bookingrepo.save(booking);
	}

	@Override
	public void deletebooking(Integer bookingId) {
		bookingrepo.deleteById(bookingId);
	}

	@Override
	public Booking findbookingbyid(Integer bookingId) {
		
		return bookingrepo.findById(bookingId).orElse(null);
	}

	@Override
	public List<Booking> findallbooking() {
		
		return  bookingrepo.findAll();
	}

}

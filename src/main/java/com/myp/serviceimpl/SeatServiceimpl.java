package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.SeatRepository;
import com.myp.repo.entity.Seat;
import com.myp.service.SeatService;
@Service
public class SeatServiceimpl implements SeatService {
	@Autowired
	private SeatRepository seatrepo;

	@Override
	public Seat addseat(Seat seat) {

		return seatrepo.save(seat);
	}

	@Override
	public Seat upateseat(Seat seat) {
		// TODO Auto-generated method stub
		return seatrepo.save(seat);
	}

	@Override
	public void deleteseat(Integer seatId) {
		seatrepo.deleteById(seatId);
		
	}

	@Override
	public Seat findseatbyid(Integer seatId) {
		
		return seatrepo.findById(seatId).orElse(null);
	}

	@Override
	public List<Seat> findallscreen() {
		
		return seatrepo.findAll();
	}

}

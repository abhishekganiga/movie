package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.BookedseatRepository;
import com.myp.repo.entity.Bookedseat;
import com.myp.service.BookedseatService;

@Service
public class BookedseatServiceimpl implements BookedseatService {
	@Autowired
	private BookedseatRepository bookedseatrepo;

	@Override
	public Bookedseat addbookedseat(Bookedseat bookedseat) {
		
		return bookedseatrepo.save(bookedseat);
	}

	@Override
	public Bookedseat updatebookedseat(Bookedseat bookedseat) {
		
		return bookedseatrepo.save(bookedseat);
	}

	@Override
	public void deletebookedseat(Integer bookedseatId) {
		bookedseatrepo.deleteById(bookedseatId);
		
	}

	@Override
	public Bookedseat findbookedseatbyid(Integer bookeseatId) {
		
		return bookedseatrepo.findById(bookeseatId).orElse(null);
	}

	@Override
	public List<Bookedseat> findallbookedseat() {
		
		return bookedseatrepo.findAll();
	}

}

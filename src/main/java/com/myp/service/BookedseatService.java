package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Bookedseat;

public interface BookedseatService {
	
	Bookedseat addbookedseat (Bookedseat bookedseat);
	
	Bookedseat updatebookedseat(Bookedseat bookedseat);
	
	void deletebookedseat(Integer  bookedseatId);
	
	Bookedseat findbookedseatbyid(Integer bookeseatId);
	
	List<Bookedseat> findallbookedseat();

}

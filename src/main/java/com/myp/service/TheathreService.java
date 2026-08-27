package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Theathre;

public interface TheathreService {
	
	Theathre addtheatre (Theathre theathre);
	
	Theathre updatetheatre (Theathre theathre);
	
	void deletetheatre (Integer theathreId);
	
	Theathre findtheatrebyid (Integer theathreId);
	
	List<Theathre>findalltheathre();
	
	
	

}

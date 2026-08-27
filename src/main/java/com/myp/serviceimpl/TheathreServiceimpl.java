package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.TheathreRepository;
import com.myp.repo.entity.Theathre;
import com.myp.service.TheathreService;
@Service
public class TheathreServiceimpl implements TheathreService {
	@Autowired
	private TheathreRepository theathrerepo;

	@Override
	public Theathre addtheatre(Theathre theathre) {
		
		return theathrerepo.save(theathre);
	}

	@Override
	public Theathre updatetheatre(Theathre theathre) {
		
		return theathrerepo.save(theathre);
	}

	@Override
	public void deletetheatre(Integer theathreId) {
		theathrerepo.deleteById(theathreId);
		
	}

	@Override
	public Theathre findtheatrebyid(Integer theathreId) {
		
		return theathrerepo.findById(theathreId).orElse(null);
	}

	@Override
	public List<Theathre> findalltheathre() {
		
		return theathrerepo.findAll();
	}


}

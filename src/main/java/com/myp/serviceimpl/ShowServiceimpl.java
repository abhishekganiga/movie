package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.ShowRepository;
import com.myp.repo.entity.Show;
import com.myp.service.ShowService;
@Service
public class ShowServiceimpl implements ShowService {
	@Autowired
	private ShowRepository showrepo;

	@Override
	public Show addshow(Show show) {
		
		return showrepo.save(show) ;
	}

	@Override
	public Show update(Show show) {
	
		return showrepo.save(show);
	}

	@Override
	public void deleteshowbyid(Integer showId) {
		showrepo.deleteById(showId);
		
	}

	@Override
	public Show findbyshowid(Integer showId) {
		
		return showrepo.findById(showId).orElse(null);
	}

	@Override
	public List<Show> findallshow() {
		
		return  showrepo.findAll();
	}

}

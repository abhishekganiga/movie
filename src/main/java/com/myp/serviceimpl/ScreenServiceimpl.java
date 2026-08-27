package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.ScreenRepository;
import com.myp.repo.entity.Screen;
import com.myp.service.ScreenService;
@Service
public class ScreenServiceimpl implements ScreenService {
	@Autowired
	private ScreenRepository screenrepo;

	@Override
	public Screen addscreen(Screen screen) {
		return screenrepo.save(screen);
	}

	@Override
	public Screen upatescreen(Screen screen) {
		
		return screenrepo.save(screen);
	}

	@Override
	public void deletescreen(Integer screenId) {
		screenrepo.deleteById(screenId);
	
		
	}

	@Override
	public Screen findscreenbyid(Integer screenId) {
		
		return screenrepo.findById(screenId).orElse(null);
	}

	@Override
	public List<Screen> findallscreen() {
		
		return screenrepo.findAll();
	}

}

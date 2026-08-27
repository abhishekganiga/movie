package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Screen;

public interface ScreenService {
	
	Screen addscreen(Screen screen);
	
	Screen upatescreen(Screen screen);
	
	void deletescreen(Integer screenId);
	
	Screen findscreenbyid(Integer screenId);
	
	List<Screen>findallscreen();

}

package com.myp.repo;

import org.springframework.data.jpa.repository.JpaRepository;


import com.myp.repo.entity.Screen;

public interface ScreenRepository extends JpaRepository<Screen, Integer> {

}

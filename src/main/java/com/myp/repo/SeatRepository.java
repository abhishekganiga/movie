package com.myp.repo;

import org.springframework.data.jpa.repository.JpaRepository;


import com.myp.repo.entity.Seat;

public interface SeatRepository  extends JpaRepository<Seat, Integer>{

}

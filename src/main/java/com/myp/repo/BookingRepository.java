package com.myp.repo;

import org.springframework.data.jpa.repository.JpaRepository;


import com.myp.repo.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

}

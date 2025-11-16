package com.rajnibhatia.smartbabysitting.repository;

import com.rajnibhatia.smartbabysitting.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}


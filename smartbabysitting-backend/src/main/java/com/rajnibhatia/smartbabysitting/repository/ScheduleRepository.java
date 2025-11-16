package com.rajnibhatia.smartbabysitting.repository;

import com.rajnibhatia.smartbabysitting.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}


package com.spms.repository;

import com.spms.entity.InterviewSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewScheduleRepository
        extends JpaRepository<InterviewSchedule, Long> {
}
package com.example.app.service;

import java.time.LocalDate;
import java.util.List;

import com.example.app.domain.Schedule;

public interface ScheduleService {

	List<Schedule> getSchedulesByChild(int childId);

    void createSchedule(int childId, LocalDate date, String content);
}

package com.example.app.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.app.domain.Schedule;

@Service
public class ScheduleServiceImpl implements ScheduleService {

	@Override
	public List<Schedule> getSchedulesByChild(int childId) {
		// TODO 自動生成されたメソッド・スタブ
		return null;
	}

	@Override
	public void createSchedule(int childId, LocalDate date, String content) {
		// TODO 自動生成されたメソッド・スタブ
		
	}

}

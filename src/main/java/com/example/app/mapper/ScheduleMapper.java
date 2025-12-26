package com.example.app.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.app.domain.Schedule;

@Mapper 
public interface ScheduleMapper {

	// 子ユーザーのスケジュール取得
	List<Schedule> findByChildId(@Param("childId") int childId);
	
	// スケジュール登録
	int insertSchedule(Schedule schedule);
	
}

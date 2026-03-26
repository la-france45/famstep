package com.example.app.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import com.example.app.validation.TargetPoint;
import com.example.app.validation.TotalPoint;

import lombok.Data;

@Data
public class Point {

	private int childId;
	
	@NotNull(message = "獲得ポイントを入力してください", groups = {TotalPoint.class})
	@Min(value = 0, groups = {TotalPoint.class})
	@Max(value = 9999, groups = {TotalPoint.class})
	private Integer totalPoint;
	
	@NotNull(message = "目標ポイントを入力してください", groups = {TargetPoint.class})
	@Min(value = 0, groups = {TargetPoint.class})
	@Max(value = 9999,groups = {TargetPoint.class})
	private Integer targetPoint;
	
}

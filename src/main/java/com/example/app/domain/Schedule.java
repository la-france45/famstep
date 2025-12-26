package com.example.app.domain;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Schedule {

	private int id;
	private int childId;
	private LocalDate date;
	private String content;
	
}

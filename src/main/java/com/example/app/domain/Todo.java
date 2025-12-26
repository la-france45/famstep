package com.example.app.domain;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Todo {

	private int id;
	private int childId;
	private String title;
	private boolean status;
	private int point;
	private LocalDate dueDate;
	
}

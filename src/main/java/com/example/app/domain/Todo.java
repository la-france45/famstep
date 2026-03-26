package com.example.app.domain;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class Todo {

	private int id;
	private int childId;
	
	@NotBlank(message = "タイトルを入力してください")
	@Size(max = 100, message = "タイトルは100文字以内で入力してください")
	private String title;
	
	private boolean status;
	
	@NotNull(message = "ポイントを入力してください")
	@Min(value = 0, message="ポイントは0以上で入力してください")
	@Max(value = 999, message="ポイントは999以下で入力してください")
	private Integer point;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dueDate;
	
}

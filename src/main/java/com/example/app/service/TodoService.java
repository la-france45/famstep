package com.example.app.service;

import java.time.LocalDate;
import java.util.List;

import com.example.app.domain.Todo;

public interface TodoService {

	List<Todo> getTodosByChild(int childId);
	
	Todo getTodoById(int todoId);

    void createTodo(int childId, String title, LocalDate dueDate, Integer point);
    
    void updateTodo(int todoId, int childId, String title, LocalDate dueDate, Integer point);

    void deleteTodo(int todoId);
    
    void completeTodo(int todoId);
}

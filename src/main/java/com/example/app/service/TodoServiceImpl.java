package com.example.app.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.domain.Todo;
import com.example.app.mapper.PointMapper;
import com.example.app.mapper.TodoMapper;

@Service
public class TodoServiceImpl implements TodoService {

	private final TodoMapper todoMapper;
	private final PointMapper pointMapper;

	public TodoServiceImpl(TodoMapper todoMapper, PointMapper pointMapper) {
		this.todoMapper = todoMapper;
		this.pointMapper = pointMapper;
	}

	/**
	 * 子ユーザーのTODO一覧取得
	 */
	@Override
	public List<Todo> getTodosByChild(int childId) {
		return todoMapper.findByChildId(childId);
	}

	/**
	 * 編集対象TODOを1件取得
	 */
	@Override
	public Todo getTodoById(int todoId) {
		return todoMapper.findById(todoId);
	}

	/**
	 * TODO新規登録
	 */
	@Override
	public void createTodo(int childId, String title, LocalDate dueDate, Integer point) {
		Todo todo = new Todo();
        todo.setChildId(childId);
        todo.setTitle(title);
        todo.setDueDate(dueDate);
        todo.setPoint(point);
        todo.setStatus(false);

        todoMapper.insertTodo(todo);
	}

	/**
	 * TODO更新（編集）
	 */
	@Override
	public void updateTodo(
			int todoId,
			int childId,
			String title,
			LocalDate dueDate,
			Integer point) {

		 Todo todo = new Todo();
	        todo.setId(todoId);
	        todo.setChildId(childId);
	        todo.setTitle(title);
	        todo.setDueDate(dueDate);
	        todo.setPoint(point);

	        todoMapper.updateTodo(todo);
	}

	 /**
     * TODO削除
     */
    @Override
    public void deleteTodo(int todoId) {
        
    	int deletedCount = todoMapper.deleteTodo(todoId);
    	
    	if (deletedCount == 0) {
    		throw new IllegalStateException("削除対象のTODOが存在しません");
    	}
    	
    }

	/**
	 * TODO完了処理
	 * ・TODOを完了状態に更新
	 * ・獲得ポイントを累計ポイントに加算
	 */
	@Override
	@Transactional
	public void completeTodo(int todoId) {

		// ① TODO情報取得
		Todo todo = todoMapper.findById(todoId);

		if (todo == null || todo.isStatus()) {
			// 存在しない or 既に完了
			return;
		}

		// ② TODOを完了状態に更新
		todoMapper.updateStatus(todoId, true);

		// ③ ポイント加算
		pointMapper.updateTotalPoint(
				todo.getChildId(),
				todo.getPoint());

	}

}

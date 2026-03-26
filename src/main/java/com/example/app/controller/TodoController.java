package com.example.app.controller;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.app.domain.Todo;
import com.example.app.domain.User;
import com.example.app.service.LoginService;
import com.example.app.service.TodoService;

@Controller
@RequestMapping("/todo")
public class TodoController {

	private final TodoService todoService;
	private final LoginService loginService;

	public TodoController(TodoService todoService, LoginService loginService) {
		this.todoService = todoService;
		this.loginService = loginService;
	}

	/**
	 * TODO管理画面表示（親）
	 */
	@GetMapping("/edit")
	public String showEdit(
			@RequestParam(required = false) Integer childId,
			@RequestParam(required = false) Integer todoId,
			@SessionAttribute("loginUser") User loginUser,
			Model model) {

		
		// 子ユーザー一覧
		List<User> childList = loginService.getAllChildren();
		model.addAttribute("childList", childList);

		int targetChildId = (childId != null)
				? childId
				: childList.get(0).getId();

		model.addAttribute("selectedChildId", targetChildId);

		// TODO一覧
		model.addAttribute("todoList",
				todoService.getTodosByChild(targetChildId));

		// 編集対象TODO（あれば）
		if (todoId != null) {
			Todo todo = todoService.getTodoById(todoId);
			model.addAttribute("editTodo", todo);
		}

		// 新規用 or 編集用のフォームオブジェクト
		if (todoId != null) {
			Todo todo = todoService.getTodoById(todoId);
			model.addAttribute("todo", todo);
		} else {
			Todo todo = new Todo();
			todo.setChildId(targetChildId);
			model.addAttribute("todo", todo);
		}
		
		model.addAttribute("today", LocalDate.now());


		return "todo_edit";
	}

	/**
	 * TODO新規登録（親）
	 */
	@PostMapping("/edit/create")
	public String create(
			@SessionAttribute("loginUser") User loginUser,
			@Valid @ModelAttribute Todo todo,
			Errors errors,
			Model model) {
		// System.out.println(11111); エラーチェックのために入力
		
		if (errors.hasErrors()) {
			// 再表示用データ
			List<User> childList = loginService.getAllChildren();
			model.addAttribute("childList", childList);
			model.addAttribute("selectedChildId", todo.getChildId());
			model.addAttribute("todoList",
					todoService.getTodosByChild(todo.getChildId()));
			return "todo_edit";
		}

		todoService.createTodo(
				todo.getChildId(),
				todo.getTitle(),
				todo.getDueDate(),
				todo.getPoint());

		return "redirect:/todo/edit?childId=" + todo.getChildId();
	}

	/**
	 * TODO更新（親）
	 */
	@PostMapping("/edit/update")
	public String update(
			@SessionAttribute("loginUser") User loginUser,
			@Valid @ModelAttribute Todo todo,
			Errors errors,
			Model model) {

		
		if (errors.hasErrors()) {
			List<User> childList = loginService.getAllChildren();
			model.addAttribute("childList", childList);
			model.addAttribute("selectedChildId", todo.getChildId());
			model.addAttribute("todoList",
					todoService.getTodosByChild(todo.getChildId()));
			return "todo_edit";
		}

		todoService.updateTodo(
				todo.getId(),
				todo.getChildId(),
				todo.getTitle(),
				todo.getDueDate(),
				todo.getPoint());

		return "redirect:/todo/edit?childId=" + todo.getChildId();
	}

	/**
	 * TODO削除（親）
	 */
	@PostMapping("/edit/delete")
	public String delete(
			@SessionAttribute("loginUser") User loginUser,
			@RequestParam int todoId,
			@RequestParam int childId,
			RedirectAttributes redirectAttributes) {
		
		
		// FlashAttributeを設定
		try {
			
			// TODO削除
			todoService.deleteTodo(todoId);
			redirectAttributes.addFlashAttribute(
					"successMessage", "TODOを削除しました"
					);
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute(
					"errorMessage", "TODOの削除に失敗しました"
					);
		}
		
		return "redirect:/todo/edit?childId=" + childId;
	}

	/**
	 * TODO完了処理（子）
	 */
	@PostMapping("/complete")
	public String completeTodo(
			@SessionAttribute("loginUser") User loginUser,
			@RequestParam int todoId) {

		// 完了処理（ポイント加算含む）
		todoService.completeTodo(todoId);
		
		// 表示はGET /topに任せる
		return "redirect:/top?from=todoComplete";
	}

}

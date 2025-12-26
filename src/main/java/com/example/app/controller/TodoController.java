package com.example.app.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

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

        if (!loginUser.isParent()) {
            return "redirect:/top";
        }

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

        return "todo_edit";
    }

    /**
     * TODO新規登録（親）
     */
    @PostMapping("/create")
    public String create(
            @RequestParam int childId,
            @RequestParam String title,
            @RequestParam(required = false) LocalDate dueDate,
            @RequestParam int point) {

    	 todoService.createTodo(childId, title, dueDate, point);
         return "redirect:/todo/edit?childId=" + childId;
     }
    
       
    /**
     * TODO更新（親）
     */
    @PostMapping("/update")
    public String update(
            @RequestParam int todoId,
            @RequestParam int childId,
            @RequestParam String title,
            @RequestParam(required = false) LocalDate dueDate,
            @RequestParam int point) {

    	 todoService.updateTodo(todoId, childId, title, dueDate, point);
         return "redirect:/todo/edit?childId=" + childId;
     }
	    
    /**
     * TODO削除（親）
     */
    @PostMapping("/delete")
    public String delete(
            @RequestParam int todoId,
            @RequestParam int childId) {

        todoService.deleteTodo(todoId);
        return "redirect:/todo/edit?childId=" + childId;
    }

	    /**
	     * TODO完了処理（子）
	     */
	    @PostMapping("/complete")
	    public String completeTodo(
	            @RequestParam int todoId) {

	        // 完了処理（ポイント加算含む）
	        todoService.completeTodo(todoId);

	        // 表示はGET /topに任せる
	        return "redirect:/top";
	    }
	
}

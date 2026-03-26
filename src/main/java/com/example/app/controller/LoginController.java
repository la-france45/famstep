package com.example.app.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.app.domain.User;
import com.example.app.service.LoginService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {

	private final LoginService loginService;
	
	// ログイン画面表示
	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("user", new User());
		return "login";
	}
	
	// ログイン処理
	@PostMapping("/login")
	public String doLogin(
			@Valid @ModelAttribute("user") User user,
			Errors errors,
			HttpSession session,
			Model model) {
		
		if(errors.hasErrors()) {
			return "login";
		}
		
		// 認証処理
		User loginUser = loginService.authenticate(user.getLoginId(),user.getPassword());
		
		// 認証失敗
		if(loginUser == null) {
			model.addAttribute("error", "ログインIDまたはパスワードが正しくありません");
			return "login";
		}
		
		// 認証成功→セッションに保存
		session.setAttribute("loginUser", loginUser);
		
		return "redirect:/top";
	}
	
	// ログアウト処理
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate(); // セッション破棄
		return "redirect:/login";
	}
	
}

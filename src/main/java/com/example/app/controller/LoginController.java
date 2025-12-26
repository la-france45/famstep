package com.example.app.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.app.domain.User;
import com.example.app.service.LoginService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {

	private final LoginService loginService;
	
	// ログイン画面表示
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	// ログイン処理
	@PostMapping("/login")
	public String doLogin(
			@RequestParam String loginId,
			@RequestParam String password,
			HttpSession session,
			Model model) {
		
		// 認証処理
		User user = loginService.authenticate(loginId,password);
		
		// 認証失敗
		if(user == null) {
			model.addAttribute("error", "ログインIDまたはパスワードが正しくありません");
			return "login";
		}
		
		// 認証成功→セッションに保存
		session.setAttribute("loginUser", user);
		
		return "redirect:/top";
	}
	
	// ログアウト処理
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate(); // セッション破棄
		return "redirect:/login";
	}
	
}

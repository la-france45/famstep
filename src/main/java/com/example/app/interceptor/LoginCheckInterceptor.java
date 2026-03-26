package com.example.app.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginCheckInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(
			HttpServletRequest request,
			HttpServletResponse response,
			Object handler) throws Exception {
		
		// セッション取得（セッションが存在しない場合はnullを返す）
		HttpSession session = request.getSession(false);
		
		if(session == null || session.getAttribute("loginUser") == null) {
			// 未ログイン→ログイン画面へ
			response.sendRedirect(request.getContextPath() + "/login");
			return false; // Controllerへ進ませない
		}
		
		return true; // OK → 次のInterceptor or Controllerへ
	}
}

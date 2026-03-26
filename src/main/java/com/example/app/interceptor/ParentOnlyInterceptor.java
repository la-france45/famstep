package com.example.app.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.app.domain.User;

@Component
public class ParentOnlyInterceptor implements HandlerInterceptor {
	
	@Override
	public boolean preHandle(
			HttpServletRequest request,
			HttpServletResponse response,
			Object handler) throws Exception {
		
		// セッション取得（セッションが存在しない場合は、新規作成せずnullを返す）
		HttpSession session = request.getSession(false);
		if (session == null) {
		    response.sendRedirect(request.getContextPath() + "/login");
		    return false;
		}

		
		// セッションに保存されているユーザー情報を取得
		User loginUser = (User) session.getAttribute("loginUser");
		// 親ユーザーでなければ返す
		if (loginUser == null || !loginUser.isParent()) {
			response.sendRedirect(request.getContextPath() + "/top");
			return false; // Controllerへ進ませない
		}
		
		return true; // 通過を許可
	}

	
}

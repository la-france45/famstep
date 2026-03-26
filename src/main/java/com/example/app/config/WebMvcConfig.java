package com.example.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.app.interceptor.LoginCheckInterceptor;
import com.example.app.interceptor.ParentOnlyInterceptor;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

	private final LoginCheckInterceptor loginCheckInterceptor;
	private final ParentOnlyInterceptor parentOnlyInterceptor;
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		
		// ログインチェック（全体）
		registry.addInterceptor(loginCheckInterceptor)
		.addPathPatterns("/**")
		.excludePathPatterns(
				"/login",
				"/css/**",
				"/js/**"
		)
		.order(1);
		
		// 親専用チェック
		registry.addInterceptor(parentOnlyInterceptor)
		.addPathPatterns(
				"/todo/edit/**",
				"/point/edit/**",
				"/schedule/edit/**"
		)
		.order(2);
	}
}

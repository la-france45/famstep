package com.example.app.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class User {

	private int id;
	
	@NotBlank(message = "ログインIDは必須です")
	@Size(min = 4, max = 16, message = "ログインIDは16文字以内で入力してください")
	private String loginId;
	
	@NotBlank(message = "パスワードは必須です")
	@Size(min = 4, max = 64, message = "パスワードは64文字以内で入力してください")
	private String password;
	private String name;
	private String role;
	
	// 業務的な補助メソッド
	public boolean isParent() {
		return "PARENT".equals(role);
	}
	
	public boolean isChild() {
		return "CHILD".equals(role);
	}
}

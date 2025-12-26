package com.example.app.domain;

import lombok.Data;

@Data
public class User {

	private int id;
	private String loginId;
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

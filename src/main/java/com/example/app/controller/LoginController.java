package com.example.app.controller;

import org.springframework.stereotype.Controller;

import com.example.app.service.LoginService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {

	private final LoginService loginservice;
	
	
	
}

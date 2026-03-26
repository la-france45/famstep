package com.example.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.example.app.domain.User;
import com.example.app.service.MessageService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MessageController {

	private final MessageService messageService;
	
	@PostMapping("/message/update")
	public String updateMessage(
			@SessionAttribute(value = "loginUser",required = false)User loginUser,
			@RequestParam String message){
		
		if(loginUser == null) {
			return "redirect:/login";
		}
		
		messageService.updateMessage(loginUser.getId(),message);
		
		return "redirect:/top";
	}
}

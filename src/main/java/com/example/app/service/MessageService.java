package com.example.app.service;

import java.util.List;

import com.example.app.domain.Message;

public interface MessageService {

	List<Message> getAllMessages();

    void updateMessage(int userId, String message);
}

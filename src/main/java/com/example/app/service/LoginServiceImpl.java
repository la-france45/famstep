package com.example.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.app.domain.User;
import com.example.app.mapper.UserMapper;

@Service
public class LoginServiceImpl implements LoginService {

	private final UserMapper userMapper;

    public LoginServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User authenticate(String loginId, String password) {

        // ① login_id でユーザー取得
        User user = userMapper.findByLoginId(loginId);

        if (user == null) {
            return null;
        }

        // ② パスワード判定（Service責務）
        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }

	@Override
	public List<User> getAllChildren() {
		return userMapper.findAllChildren();
	}

    
	
}

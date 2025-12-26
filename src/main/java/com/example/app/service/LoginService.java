package com.example.app.service;

import java.util.List;

import com.example.app.domain.User;

public interface LoginService {

	 /**
     * ログイン認証
     * @param loginId ログインID
     * @param password パスワード
     * @return 認証成功時はUser、失敗時はnull
     */
    User authenticate(String loginId, String password);

    /**
     * 子ユーザー一覧取得（親用）
     */
    List<User> getAllChildren();
	
}

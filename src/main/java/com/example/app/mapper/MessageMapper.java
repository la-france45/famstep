package com.example.app.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.app.domain.Message;

@Mapper
public interface MessageMapper {

	// 全ユーザーのメッセージ取得
	List<Message> findAll();
	
	// メッセージ更新
	int updateMessage(@Param("userId") int userId,
					  @Param("message") String message);
}

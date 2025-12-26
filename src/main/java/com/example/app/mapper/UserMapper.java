package com.example.app.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.app.domain.User;

@Mapper
public interface UserMapper {

	User findByLoginId(@Param("loginId") String loginId);
	
	List<User> findAllChildren();
}

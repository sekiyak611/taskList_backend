package com.example.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.app.mapper.UserMapper;
import com.example.app.model.User;

/**
 * ユーザーコントローラー
 */
@RestController
public class UserController {

	/**
	 * ユーザーマッパー
	 */
    private final UserMapper userMapper;

    /**
	 * コンストラクタ
	 * 
	 * @param userMapper ユーザーマッパー
	 */
    public UserController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 全ユーザー取得
     * @return ユーザーリスト
     */
    @GetMapping("/users")
    public List<User> getUsers() {
        return userMapper.findAll();
    }
}
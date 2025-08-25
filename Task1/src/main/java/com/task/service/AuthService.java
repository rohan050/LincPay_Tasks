package com.task.service;

import com.task.jpa.entity.User;

public interface AuthService {
	User signup(User user);
	String signin(String username,String password);
}

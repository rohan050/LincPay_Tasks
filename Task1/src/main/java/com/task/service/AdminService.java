package com.task.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.task.jpa.entity.User;

public interface AdminService {
	ResponseEntity<User> addUser(User user);
	ResponseEntity<User> updateUser(Long id,User user);
	ResponseEntity<String> deleteUser(Long id);
	ResponseEntity<List<User>> getAllUsers();
	ResponseEntity<User>getUserById(Long id); 
}

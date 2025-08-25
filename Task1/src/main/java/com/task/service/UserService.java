package com.task.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.task.jpa.entity.User;

public interface UserService {
	ResponseEntity<List<User>> getAllUsers();
	ResponseEntity<Optional<User>> getUserById(Long id);
}

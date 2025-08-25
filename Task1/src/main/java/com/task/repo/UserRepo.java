package com.task.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.jpa.entity.User;

public interface UserRepo extends JpaRepository<User, Long>{
	Optional<User> findByUsername(String username);
}

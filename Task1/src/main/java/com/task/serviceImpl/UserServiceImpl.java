package com.task.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.task.jpa.entity.User;
import com.task.repo.UserRepo;
import com.task.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
	private final UserRepo userRepo;

	@Override
	public ResponseEntity<Optional<User>> getUserById(Long id){
		Optional<User> userOpt=userRepo.findById(id);
		if(userOpt.isPresent()) {
			return ResponseEntity.ok(userOpt);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@Override
	public ResponseEntity<List<User>> getAllUsers(){
		return ResponseEntity.ok(userRepo.findAll());
	}
	
}

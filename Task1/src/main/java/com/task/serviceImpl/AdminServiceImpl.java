package com.task.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.task.jpa.entity.User;
import com.task.repo.UserRepo;
import com.task.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService{
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public ResponseEntity<User> addUser(User user){
		if(userRepo.findByUsername(user.getUsername()).isPresent()) {
			throw new RuntimeException("User already exists with username:"+user.getUsername());
		}
		user.setRole(user.getRole().toUpperCase());
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return ResponseEntity.ok(userRepo.save(user));
	}
	@Override
	public ResponseEntity<User> updateUser(Long id, User user){
		User existingUser=userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found with ID: "+id));
		
		existingUser.setUsername(user.getUsername()!=null?user.getUsername():existingUser.getUsername());
		existingUser.setEmail(user.getEmail()!=null? user.getEmail():existingUser.getEmail());
		existingUser.setRole(user.getRole()!=null?user.getRole().toUpperCase(): existingUser.getRole());
		
		if(user.getPassword()!=null && !user.getPassword().isEmpty()) {
			existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
		}
		return ResponseEntity.ok(userRepo.save(existingUser));
	}
	
	@Override
	public ResponseEntity<String> deleteUser(Long id){
		if(!userRepo.existsById(id)) {
			throw new RuntimeException("User not found with ID: "+id);
		}
		userRepo.deleteById(id);
		return ResponseEntity.ok("User with ID "+id+" deleted Successfully.");
	}
	
	@Override
	public ResponseEntity<List<User>> getAllUsers(){
		return ResponseEntity.ok(userRepo.findAll());
	}
	
	@Override
	public ResponseEntity<User> getUserById(Long id){
		return ResponseEntity.ok(userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found with ID: "+ id)));
	}
}

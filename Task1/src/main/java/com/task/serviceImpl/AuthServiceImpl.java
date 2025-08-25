package com.task.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.task.jpa.entity.User;
import com.task.repo.UserRepo;
import com.task.security.JwtUtil;
import com.task.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final JwtUtil jwtUtil;

    private final AuthenticationManager authenticationManager;
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	 @Autowired
	 public AuthServiceImpl(AuthenticationManager authenticationManager,JwtUtil jwtUtil) {
	       this.authenticationManager = authenticationManager;
	       this.jwtUtil = jwtUtil;
	 }	
	 @Override
	 public User signup(User user) {
	     try {
	         if (userRepo.findByUsername(user.getUsername()).isPresent()) {
	             throw new RuntimeException("User with username '" + user.getUsername() + "' already exists");
	         }

	         user.setRole(user.getRole().toUpperCase());

	         user.setPassword(passwordEncoder.encode(user.getPassword()));
	         return userRepo.save(user);
	     } catch (Exception e) {
	         throw new RuntimeException("Error while registering user: " + e.getMessage(), e);
	     }
	 }

	@Override
	public String signin(String username, String password) {
		try {
		Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		if(authentication.isAuthenticated()) {
			return jwtUtil.generateToken(username);
		}else {
			throw new RuntimeException("Invalid Credentials");	
		}
		}catch(Exception e) {
            throw new RuntimeException("Authentication failed: " + e.getMessage(), e);
		}
	}
}

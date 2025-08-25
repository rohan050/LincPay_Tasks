package com.task.conroller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.task.jpa.entity.User;
import com.task.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private AuthService authService;
	
	@PostMapping("/signup")
	public ResponseEntity<User> signup(@RequestBody User user){
		return ResponseEntity.ok(authService.signup(user));
	}
	
	@PostMapping("/signin")
	public ResponseEntity<?> signin(@RequestParam String username,@RequestParam String password) {
			String token=authService.signin(username, password);
	        return ResponseEntity.ok(Map.of("token", token));
	    }
}

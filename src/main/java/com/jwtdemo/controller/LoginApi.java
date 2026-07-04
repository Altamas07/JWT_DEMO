package com.jwtdemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwtdemo.dto.AuthRegister;
import com.jwtdemo.dto.AuthRequest;
import com.jwtdemo.dto.AuthResponse;
import com.jwtdemo.service.impl.AuthRequestservice;
import com.jwtdemo.service.impl.UserServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class LoginApi {

    private final PasswordEncoder encoder;

	private final AuthRequestservice service;
	private final UserServiceImpl impl;

   
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody AuthRegister authRegister){
		
		return ResponseEntity.ok(impl.register(authRegister));
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
		
		System.out.println("Loginhit");
		return ResponseEntity.ok(service.login(request));
		
	}
	
}

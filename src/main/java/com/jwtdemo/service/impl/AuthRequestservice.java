package com.jwtdemo.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jwtdemo.dto.AuthRequest;
import com.jwtdemo.dto.AuthResponse;
import com.jwtdemo.entity.User;
import com.jwtdemo.repo.Securityrepo;
import com.jwtdemo.service.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthRequestservice {

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final Securityrepo securityrepo;

	public AuthResponse login(AuthRequest authRequest) {

		authenticationManager.authenticate(UsernamePasswordAuthenticationToken
				.unauthenticated(authRequest.getUsername(), authRequest.getPassword()));

		User user = securityrepo.findByUsername(authRequest.getUsername())
				.orElseThrow(() -> new UsernameNotFoundException("not found"));
		
		String token = jwtService.generateToken(user);
		
		 
		 
		 return new AuthResponse(token);
	}
}

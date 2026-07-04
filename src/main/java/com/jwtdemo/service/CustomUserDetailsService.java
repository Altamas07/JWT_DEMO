package com.jwtdemo.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jwtdemo.entity.User;
import com.jwtdemo.repo.Securityrepo;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{

	private final Securityrepo securityrepo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user = securityrepo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("UserNotFound"));
		return user;
	}

}

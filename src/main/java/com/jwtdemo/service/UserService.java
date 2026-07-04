package com.jwtdemo.service;

import java.util.List;

import com.jwtdemo.dto.AuthRegister;
import com.jwtdemo.entity.User;

public interface UserService {

	public String register(AuthRegister register);
	public  List<User> getAll();
	public User getUserById(Long id);
	
}

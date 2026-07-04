package com.jwtdemo.service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jwtdemo.dto.AuthRegister;
import com.jwtdemo.entity.User;
import com.jwtdemo.repo.Securityrepo;
import com.jwtdemo.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final Securityrepo securityrepo;
	
	private final PasswordEncoder encoder;
	public String register(AuthRegister register) {

        if (securityrepo.findByUsername(register.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setUsername(register.getUsername());
        user.setPassword(encoder.encode(register.getPassword()));
        user.setRole(register.getRole());

        securityrepo.save(user);

        return "USER REGISTERED SUCCESSFULLY";
    }


	public List<User> getAll() {
		
		
		return securityrepo.findAll();
	}

	public User getUserById(Long id) {
	
		User user = securityrepo.findById(id).orElseThrow(()-> new RuntimeException("User nOt found"));
		
		return user;
	}

}

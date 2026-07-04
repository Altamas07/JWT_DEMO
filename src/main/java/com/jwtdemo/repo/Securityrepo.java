package com.jwtdemo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwtdemo.entity.User;
import java.util.List;

@Repository
public interface  Securityrepo extends JpaRepository<User, Long>{

	Optional<User> findByUsername(String username);
}

package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;
import com.example.demo.type.UserRole;

public interface UserRepository
		extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);

	long countByRole(UserRole role);

	boolean existsByUsername(String username);

	boolean existsByEmail(String email);
}
package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.repository.UserRepository;
import com.example.demo.type.UserRole;

@Service
@Transactional(readOnly = true)
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {

		this.userRepository = userRepository;
	}

	public long getUserCount() {

		return userRepository.count();
	}

	public long getCustomerCount() {

		return userRepository.countByRole(
				UserRole.CUSTOMER);
	}

	public long getAdminCount() {

		return userRepository.countByRole(
				UserRole.ADMIN);
	}
}
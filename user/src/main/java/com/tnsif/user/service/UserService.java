package com.tnsif.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;


import com.tnsif.user.entity.User;
import com.tnsif.user.repository.UserRepository;

@Service
	public class UserService {

	    private final UserRepository userRepository;

	    public UserService(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }

	    // Create
	    public User addUser(User user) {
	        return userRepository.save(user);
	    }

	    // Read All
	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	    // Read by ID
	    public Optional<User> getUserById(Long id) {
	        return userRepository.findById(id);
	    }

	    // Update
	    public User updateUser(Long id, User updatedUser) {
	        return userRepository.findById(id)
	                .map(user -> {
	                    user.setName(updatedUser.getName());
	                    user.setEmail(updatedUser.getEmail());
	                    user.setRole(updatedUser.getRole());
	                    return userRepository.save(user);
	                }).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
	    }

	    // Delete
	    public void deleteUser(Long id) {
	        userRepository.deleteById(id);
	    }
	}



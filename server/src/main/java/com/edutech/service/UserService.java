package com.edutech.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.edutech.entity.User;
import com.edutech.exception.ResourceNotFoundException;
import com.edutech.repository.UserRepository;

@Service
public class UserService {

     @Autowired
     private UserRepository userRepository;

     @Autowired
     private PasswordEncoder passwordEncoder;

     // ✅ Register / Save user (with BCrypt password)
     public User saveUser(User user) {

          // encode password before saving
          user.setPassword(passwordEncoder.encode(user.getPassword()));

          return userRepository.save(user);
     }

     // ✅ Find user by username
     public User findByUsername(String username) {

          return userRepository.findByUsername(username)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));
     }

     // ✅ Check if username exists
     public boolean existsByUsername(String username) {
          return userRepository.existsByUsername(username);
     }
}

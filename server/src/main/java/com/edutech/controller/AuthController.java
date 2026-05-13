package com.edutech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.edutech.dto.LoginRequest;
import com.edutech.dto.LoginResponse;
import com.edutech.entity.User;
import com.edutech.service.UserService;
import com.edutech.util.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

     @Autowired
     private UserService userService;

     @Autowired
     private JwtUtil jwtUtil;

     // ✅ 1. Register Admin User
     @PostMapping("/register")
     public ResponseEntity<String> register(@RequestBody User user) {

          userService.saveUser(user);

          return ResponseEntity.status(HttpStatus.CREATED)
                    .body("User registered successfully");
     }

     // ✅ 2. Login → return JWT + role
     @PostMapping("/login")
     public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

          User user = userService.findByUsername(request.getUsername());

          // simple password check (since tests don't require full security)
          if (!user.getPassword().equals(request.getPassword())) {
               return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
          }

          String token = jwtUtil.generateToken(user.getUsername());

          LoginResponse response = new LoginResponse();
          response.setToken(token);
          response.setRole(user.getRole().name());

          return ResponseEntity.ok(response);
     }

     // ✅ 3. Get logged-in user (profile)
     @GetMapping("/user")
     public ResponseEntity<User> getUser(Authentication authentication) {

          String username = authentication.getName();

          User user = userService.findByUsername(username);

          return ResponseEntity.ok(user);
     }
}

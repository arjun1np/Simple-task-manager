package com.task_manager.task_manager.Controller;


import com.task_manager.task_manager.JWT.JwtUtil;
import com.task_manager.task_manager.Repository.UserRepository;
import com.task_manager.task_manager.models.User;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")


public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "Username already exists";
        }

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            return "Password cannot be empty";
        }

        userRepository.save(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User existing = userRepository.findByUsername(user.getUsername());

        if (existing != null && existing.getPassword() != null
                && existing.getPassword().equals(user.getPassword())) {
            return jwtUtil.generateToken(existing.getUsername());
        }

        return "Invalid username or password";
    }
}

package com.prointern.service.impl;

import com.prointern.User.model.User;
import com.prointern.repository.UserRepository;
import com.prointern.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public String registerUser(User user, String confirmPassword) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already exists!";
        }

        if (!user.getPassword().equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully!";
    }

    @Override
    public String loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return "Login successful!";
            }
            return "Invalid password!";
        }
        return "User not found!";
    }
}

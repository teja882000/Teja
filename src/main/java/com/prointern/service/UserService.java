package com.prointern.service;

import com.prointern.User.model.User;

public interface UserService {
    String registerUser(User user, String confirmPassword);
    String loginUser(String email, String password);
}

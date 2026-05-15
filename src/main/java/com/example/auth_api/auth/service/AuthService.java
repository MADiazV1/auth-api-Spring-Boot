package com.example.auth_api.auth.service;

import com.example.auth_api.user.entity.User;
import com.example.auth_api.user.repository.UserRepository;

public class AuthService {
  private final UserRepository userRepository;

  public AuthService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User register(String username, String password, String email) {
    User user = new User();
    user.setUsername(username);
    user.setPassword(password);
    user.setEmail(email);

    userRepository.save(user);
    return user;
  }
  
}

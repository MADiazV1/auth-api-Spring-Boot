package com.example.auth_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth_api.auth.dtos.RegisterRequest;
import com.example.auth_api.aut


@RestController
public class AuthController {
  private final AuthService authService;

  @GetMapping("/auth")
  public String auth() {
    return "Auth endpoint";
  }

  @PostMapping("/auth/registr")
  public String postMethodName(@RequestBody RegisterRequest request) {
  }
  
}

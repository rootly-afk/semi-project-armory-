package com.rootly.armoryapi.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rootly.armoryapi.service.RefreshTokenService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
public class RefreshTokenController {
  
  private final RefreshTokenService refreshTokenService;

  @GetMapping ("/api/refresh")
  public Map<String, String> refresh(HttpServletRequest request) {

    String authorization = request.getHeader("Authorization");
    String refreshToken = request.getHeader("Refresh-Token");
    
    return refreshTokenService.getTokens(authorization, refreshToken);
  }

}

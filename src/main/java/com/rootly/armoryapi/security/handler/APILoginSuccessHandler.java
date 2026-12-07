package com.rootly.armoryapi.security.handler;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.google.gson.Gson;
import com.rootly.armoryapi.dto.MemberDTO;
import com.rootly.armoryapi.util.JWTUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
public class APILoginSuccessHandler implements AuthenticationSuccessHandler {

  private final JWTUtil jwtUtil;


  @Override 
  public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
    MemberDTO memberDTO = (MemberDTO) authentication.getPrincipal();
    Map<String, Object> claims = memberDTO.getClaims();

    String accessToken = jwtUtil.generateToken(claims, jwtUtil.getAccessMin());
    String refreshToken = jwtUtil.generateToken(claims, jwtUtil.getRefreshMin());

    claims.put("accessToken", accessToken);
    claims.put("refreshToken", refreshToken);

    Gson gson = new Gson();
    String jsonStr = gson.toJson(claims);

    response.setContentType("application/json; charset=UTF-8");
    PrintWriter printWriter = response.getWriter();
    printWriter.println(jsonStr);
    printWriter.close();
  }
}

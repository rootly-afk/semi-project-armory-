package com.rootly.armoryapi.security.handler;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

@Log4j2 
public class APILoginFailureHandler implements AuthenticationFailureHandler {

  @Override 
  public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {

    log.info("ERROR in LoginFailureHandler: {}", exception.getMessage());

    Gson gson = new Gson();
    String jsonStr = gson.toJson(Map.of("error", "LOGIN_FAILED"));

    response.setContentType("application/json; charset=UTF-8");
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

    PrintWriter printWriter = response.getWriter();
    printWriter.println(jsonStr);
    printWriter.close();
  }  
}

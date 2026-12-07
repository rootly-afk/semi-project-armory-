package com.rootly.armoryapi.controller.advice;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rootly.armoryapi.exception.CustomException;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

@RestControllerAdvice 
@Log4j2 
public class CustomControllerAdvice {
  

  @ExceptionHandler(CustomException.class)
  protected ResponseEntity<?> handleCustomException(CustomException e) {
    int status = e.getStatus();
    String msg = e.getMessage();

    return ResponseEntity.status(status).body(Map.of("error", msg));
  }

  @ExceptionHandler(AccessDeniedException.class)
  protected ResponseEntity<?> authorizeException(AccessDeniedException e) {

    return ResponseEntity.status(HttpServletResponse.SC_FORBIDDEN).body(Map.of("error", "FORBIDDEN"));
  }

  @ExceptionHandler(Exception.class)
  protected ResponseEntity<?> etcException(Exception e) {
    log.error("ETC EXCEPTION", e);
    
    if(e instanceof ErrorResponse errorResponse) {
      return ResponseEntity.status(errorResponse.getStatusCode()).body(Map.of("error", "ERROR"));
    }

    return ResponseEntity.status(HttpServletResponse.SC_INTERNAL_SERVER_ERROR).body(Map.of("error", "ERROR"));
  }
}

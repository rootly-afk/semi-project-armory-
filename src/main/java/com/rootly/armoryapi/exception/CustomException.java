package com.rootly.armoryapi.exception;

import lombok.Getter;

@Getter 
public class CustomException extends RuntimeException {

  private final int status;

  public CustomException(String code, int status) {
    super(code);
    this.status = status;
  }
}

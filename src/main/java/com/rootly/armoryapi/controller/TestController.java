package com.rootly.armoryapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.log4j.Log4j2;

@RestController 
@Log4j2 
public class TestController {
  
  @GetMapping ("/api/test")
  public String test() {
    return "success";
  }
}

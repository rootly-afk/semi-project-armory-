package com.rootly.armoryapi.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rootly.armoryapi.dto.MemberRegisterDTO;
import com.rootly.armoryapi.service.MemberService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/api/member")
@RequiredArgsConstructor 
public class MemberController {

  private final MemberService memberService;


  @PostMapping ("/register")
  public Map<String, String> register(@RequestBody MemberRegisterDTO memberRegisterDTO) {
    
    memberService.register(memberRegisterDTO);

    return Map.of("success", "ACCOUNT_CREATED");
  }
  
}

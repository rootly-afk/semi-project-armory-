package com.rootly.armoryapi.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rootly.armoryapi.dto.DrawResultDTO;
import com.rootly.armoryapi.dto.MemberDTO;
import com.rootly.armoryapi.service.DrawService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController 
@RequestMapping ("/api/draw")
@Log4j2 
@RequiredArgsConstructor 
public class DrawController {
  
  private final DrawService drawService;

  @GetMapping ("/remaining")
  public Map<String, Integer> getDrawRemaining(@AuthenticationPrincipal MemberDTO memberDTO) {
    String email = memberDTO.getEmail();

    int remainCount = drawService.getDrawRemainingCount(email);
    return Map.of("remaining", remainCount);
  }

  @PostMapping("")
  public DrawResultDTO getDrawResult(@AuthenticationPrincipal MemberDTO memberDTO) {
    String email = memberDTO.getEmail();
    return drawService.draw(email);
  }

}

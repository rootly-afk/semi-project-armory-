package com.rootly.armoryapi.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rootly.armoryapi.dto.ItemListDTO;
import com.rootly.armoryapi.dto.MemberDTO;
import com.rootly.armoryapi.service.ItemService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController 
@Log4j2 
@RequiredArgsConstructor 
public class ItemController {
  
  private final ItemService itemService;

  @GetMapping("/api/items")
  public List<ItemListDTO> getItems(@AuthenticationPrincipal MemberDTO memberDTO) {
    String email = memberDTO.getEmail();

    return itemService.getItemList(email);
  }
}

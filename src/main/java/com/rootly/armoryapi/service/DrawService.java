package com.rootly.armoryapi.service;

import com.rootly.armoryapi.dto.DrawResultDTO;

public interface DrawService {
  int getDrawRemainingCount(String email);
  DrawResultDTO draw(String email);
}

package com.rootly.armoryapi.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rootly.armoryapi.repository.DrawLogRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service 
@Transactional 
@Log4j2 
@RequiredArgsConstructor 
public class DrawServiceImpl implements DrawService {
  
  private final DrawLogRepository drawLogRepository;

  @Value ("${com.rootly.server.zoneid}")
  private String zoneId;
  @Value ("${com.rootly.draw.limit.per.day}") 
  private int drawLimitPerDay;

  private ZoneId kst;

  @PostConstruct 
  private void init() {
    kst = ZoneId.of(zoneId);
  }

  @Override
  public int getDrawRemainingCount(String email) {
    LocalDateTime todayStart  = LocalDate.now(kst).atStartOfDay();
    int remain = Math.max(drawLimitPerDay - (int) drawLogRepository.getDrawCountPerDay(email, todayStart),0);
    return remain;
  }

}

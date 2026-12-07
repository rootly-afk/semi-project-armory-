package com.rootly.armoryapi.repository;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.rootly.armoryapi.entity.DrawLog;
import com.rootly.armoryapi.entity.Item;
import com.rootly.armoryapi.entity.Member;

@SpringBootTest 
public class DrawLogRepositoryTests {
  
  @Autowired 
  private DrawLogRepository drawLogRepository;
  @Autowired 
  private MemberRepository memberRepository;
  @Autowired 
  private ItemRepository itemRepository;

  @Test 
  public void insertTest() {
    Member member = memberRepository.findById("admin@armory.com").orElseThrow();
    Item item = itemRepository.findById(5L).orElseThrow();

    DrawLog drawLog1 = DrawLog
    .builder()
    .member(member)
    .item(item)
    .drawnAt(LocalDateTime.now())
    .build();
    DrawLog drawLog2 = DrawLog
    .builder()
    .member(member)
    .item(item)
    .drawnAt(LocalDateTime.now())
    .build();

    DrawLog drawLog3 = DrawLog
    .builder()
    .member(member)
    .item(item)
    .drawnAt(LocalDateTime.now().minusDays(1L))
    .build();

    drawLogRepository.save(drawLog1);
    drawLogRepository.save(drawLog2);
    drawLogRepository.save(drawLog3);
  }
}

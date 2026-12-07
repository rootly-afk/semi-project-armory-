package com.rootly.armoryapi.repository;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.rootly.armoryapi.entity.Item;
import com.rootly.armoryapi.entity.ItemCollection;
import com.rootly.armoryapi.entity.Member;

import lombok.extern.log4j.Log4j2;

@SpringBootTest 
@Log4j2 
public class ItemCollectionRepositoryTests {
  
  @Autowired 
  private ItemCollectionRepository itemCollectionRepository;
  @Autowired 
  private MemberRepository memberRepository;
  @Autowired 
  private ItemRepository itemRepository;

  @Test
  public void insertTest() {
    Member member = memberRepository.findById("admin@armory.com").orElseThrow();
    Item item1 = itemRepository.findById(1L).orElseThrow();
    Item item2 = itemRepository.findById(3L).orElseThrow();
    ItemCollection itemCollection1 = ItemCollection
    .builder()
    .member(member)
    .item(item1)
    .count(1)
    .firstAcquiredAt(LocalDateTime.now())
    .build();

    ItemCollection itemCollection2 = ItemCollection
    .builder()
    .member(member)
    .item(item2)
    .count(1)
    .firstAcquiredAt(LocalDateTime.now())
    .build();

    itemCollectionRepository.save(itemCollection1);
    itemCollectionRepository.save(itemCollection2);
  } 

}

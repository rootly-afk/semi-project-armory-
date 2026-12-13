package com.rootly.armoryapi.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rootly.armoryapi.dto.DrawResultDTO;
import com.rootly.armoryapi.entity.DrawLog;
import com.rootly.armoryapi.entity.Grade;
import com.rootly.armoryapi.entity.Item;
import com.rootly.armoryapi.entity.ItemCollection;
import com.rootly.armoryapi.entity.Member;
import com.rootly.armoryapi.exception.CustomException;
import com.rootly.armoryapi.repository.DrawLogRepository;
import com.rootly.armoryapi.repository.ItemCollectionRepository;
import com.rootly.armoryapi.repository.ItemRepository;
import com.rootly.armoryapi.repository.MemberRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service 
@Transactional 
@Log4j2 
@RequiredArgsConstructor 
public class DrawServiceImpl implements DrawService {
  
  private final DrawLogRepository drawLogRepository;
  private final ItemRepository itemRepository;
  private final ItemCollectionRepository itemCollectionRepository;
  private final MemberRepository memberRepository;
  private final ModelMapper modelMapper;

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

  @Override
public DrawResultDTO draw(String email) {
  int remaining = returnRemainingOrThrowException(email);
  Grade grade = getGrade();
  Item drawItem = getItemInGrade(grade);

  Optional<ItemCollection> result = itemCollectionRepository.getCollectionByEmailAndItem(email, drawItem);
  boolean isNew = result.isEmpty();

  DrawResultDTO drawResult = makeDrawResult(drawItem, remaining, isNew);
  saveEntities(email, drawItem, result);

  return drawResult;
}

private int returnRemainingOrThrowException(String email) {
  int remaining = getDrawRemainingCount(email);
  if (remaining < 1) {
    throw new CustomException("NO_REMAIN", 429); // Too Many Requests
  }
  return remaining;
}

private int randomInt(int n) {
  return (int) (Math.random() * n);
}

Grade getGrade() { // package-private: 같은 패키지 테스트에서 확률 확인용
  int ran = randomInt(100);
  if (ran <= 49) return Grade.COMMON;
  else if (ran <= 79) return Grade.UNCOMMON;
  else if (ran <= 93) return Grade.RARE;
  else if (ran <= 98) return Grade.EPIC;
  else return Grade.LEGENDARY;
}

private Item getItemInGrade(Grade grade) {
  List<Item> itemList = itemRepository.getItemListByGrade(grade);
  int ran = randomInt(itemList.size());
  return itemList.get(ran); // 등급 목록이 비어 있으면 advice에서 500 ERROR
}

private DrawResultDTO makeDrawResult(Item item, int remaining, boolean isNew) {
  DrawResultDTO drawResult = modelMapper.map(item, DrawResultDTO.class);
  drawResult.setRemaining(remaining - 1);
  drawResult.setIsNew(isNew);
  return drawResult;
}

private void saveEntities(String email, Item item, Optional<ItemCollection> collection) {
  Member memberRef = memberRepository.getReferenceById(email);
  saveItemCollection(memberRef, item, collection);
  saveNewDrawLog(memberRef, item);
}

private void saveItemCollection(Member memberRef, Item item, Optional<ItemCollection> collection) {
  if (collection.isPresent()) {
    ItemCollection itemCollection = collection.get();
    itemCollection.changeCount(itemCollection.getCount() + 1);
  } else {
    ItemCollection newCollection = ItemCollection.builder()
        .member(memberRef).item(item).count(1)
        .firstAcquiredAt(LocalDateTime.now(kst))
        .build();
    itemCollectionRepository.save(newCollection);
  }
}

private void saveNewDrawLog(Member memberRef, Item item) {
  DrawLog newLog = DrawLog.builder()
      .member(memberRef).item(item)
      .drawnAt(LocalDateTime.now(kst))
      .build();
  drawLogRepository.save(newLog);
}

}

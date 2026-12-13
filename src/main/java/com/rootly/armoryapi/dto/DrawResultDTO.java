package com.rootly.armoryapi.dto;

import com.rootly.armoryapi.entity.Category;
import com.rootly.armoryapi.entity.Grade;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DrawResultDTO {
  // ino 없음
  private String name;
  private Category category;
  private String subType;
  private Grade grade;
  private Integer attack;
  private Integer defense;
  private Integer durability;
  private Double weight;
  private String description;
  private int remaining;
  private Boolean isNew; // JSON 키를 isNew로 내보내려고 래퍼 타입 사용
}

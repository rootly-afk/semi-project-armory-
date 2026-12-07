package com.rootly.armoryapi.dto;

import java.time.LocalDateTime;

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
public class ItemListDTO {
  
  private Long ino;

  private String name;

  private Category category;

  private String subType;

  private Grade grade;

  private Integer attack;

  private Integer defense;

  private Integer durability;

  private Double weight;

  private String description;

  private int count;

  private LocalDateTime firstAcquiredAt;
}

package com.rootly.armoryapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity 
@Table (name = "tbl_item")
@Getter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class Item {
  
  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long ino;

  private String name;

  @Enumerated (EnumType.STRING)
  private Category category;

  private String subType;

  @Enumerated (EnumType.STRING)
  private Grade grade;

  private int attack;

  private int defense;

  private int durability;

  private double weight;

  private String description;

}

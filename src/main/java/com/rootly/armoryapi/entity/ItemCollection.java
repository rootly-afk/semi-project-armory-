package com.rootly.armoryapi.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity 
@Table (
  name = "tbl_collection",
  uniqueConstraints = @UniqueConstraint (columnNames = {"member_email", "item_ino"})
)
@Getter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class ItemCollection {
  
  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long cno;

  @ManyToOne (fetch = FetchType.LAZY)
  @JoinColumn (name = "member_email")
  private Member member;

  @ManyToOne (fetch = FetchType.LAZY)
  @JoinColumn (name = "item_ino")
  private Item item;

  private int count;

  private LocalDateTime firstAcquiredAt;

  public void changeCount(int count) {
    this.count = count;
  }
}

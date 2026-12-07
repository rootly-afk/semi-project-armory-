package com.rootly.armoryapi.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity 
@Getter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
@Table (
  name = "tbl_draw_log",
  indexes =
  {
    @Index (name = "idx_draw_member_date", columnList = "member_email, drawn_at")
  }
)
public class DrawLog {
  
  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long dno;

  @ManyToOne (fetch = FetchType.LAZY)
  @JoinColumn (name = "member_email")
  private Member member;

  @ManyToOne (fetch = FetchType.LAZY)
  @JoinColumn (name = "item_ino")
  private Item item;

  private LocalDateTime drawnAt;
}

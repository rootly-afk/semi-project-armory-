package com.rootly.armoryapi.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity 
@Table (name = "tbl_member")
@Getter 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class Member {
  
  @Id 
  private String email;

  private String pw;

  private String nickname;

  @ElementCollection
  @Enumerated (EnumType.STRING)
  @Builder.Default
  private List<MemberRole> memberRoleList = new ArrayList<>();

  public void changePw(String pw) {
    this.pw = pw;
  }

  public void changeNickname(String nickname) {
    this.nickname = nickname;
  }

  public void addRole(MemberRole memberRole) {
    memberRoleList.add(memberRole);
  }

  public void clearRole() {
    memberRoleList.clear();
  }
}

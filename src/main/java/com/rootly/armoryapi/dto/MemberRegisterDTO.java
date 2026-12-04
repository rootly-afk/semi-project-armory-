package com.rootly.armoryapi.dto;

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
public class MemberRegisterDTO {
  
  private String email;

  private String pw;

  private String pwCheck;

  private String nickname;

}

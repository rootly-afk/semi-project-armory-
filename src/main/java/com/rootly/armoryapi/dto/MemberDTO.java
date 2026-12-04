package com.rootly.armoryapi.dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class MemberDTO extends User {
  
  private String email;

  private String pw;

  private String nickname;

  private List<String> roleNames = new ArrayList<>();

  public MemberDTO(String email, String pw, String nickname, List<String> roleNames) {
    super(email, pw,
      roleNames.stream().map((roleName)->
        new SimpleGrantedAuthority("ROLE_" + roleName)).collect(Collectors.toList())
    );
    this.email = email;
    this.pw = pw;
    this.nickname = nickname;
    this.roleNames = roleNames;
  }

  public Map<String, Object> getClaims() {
    Map<String, Object> dataMap = new HashMap<>();

    dataMap.put("email", email);
    dataMap.put("nickname", nickname);
    dataMap.put("roleNames", roleNames);

    return dataMap;
  }

}

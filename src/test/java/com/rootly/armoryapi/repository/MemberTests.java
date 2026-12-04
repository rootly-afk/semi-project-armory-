package com.rootly.armoryapi.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.rootly.armoryapi.entity.Member;
import com.rootly.armoryapi.entity.MemberRole;

@SpringBootTest 
public class MemberTests {
  
  @Autowired 
  private MemberRepository memberRepository;

  @Autowired 
  private PasswordEncoder passwordEncoder;

  @Test 
  public void testAddUser() {

    Member admin = Member
    .builder()
    .email("admin@armory.com")
    .pw(passwordEncoder.encode("admin"))
    .nickname(MemberRole.ADMIN.name())
    .build();

    

    admin.addRole(MemberRole.USER);
    admin.addRole(MemberRole.MANAGER);
    admin.addRole(MemberRole.ADMIN);

    Member manager = Member
    .builder()
    .email("manager@armory.com")
    .pw(passwordEncoder.encode("manager"))
    .nickname(MemberRole.MANAGER.name())
    .build();

    manager.addRole(MemberRole.USER);
    manager.addRole(MemberRole.MANAGER);

    Member user = Member
    .builder()
    .email("user@armory.com")
    .pw(passwordEncoder.encode("user"))
    .nickname(MemberRole.USER.name())
    .build();

    user.addRole(MemberRole.USER);

    memberRepository.save(admin);
    memberRepository.save(manager);
    memberRepository.save(user);
  }

}

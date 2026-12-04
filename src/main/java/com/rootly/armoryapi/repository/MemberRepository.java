package com.rootly.armoryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rootly.armoryapi.entity.Member;

public interface MemberRepository extends JpaRepository<Member, String> {
  
}

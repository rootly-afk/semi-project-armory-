package com.rootly.armoryapi.security;

import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rootly.armoryapi.dto.MemberDTO;
import com.rootly.armoryapi.entity.Member;
import com.rootly.armoryapi.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Transactional 
@Service 
@RequiredArgsConstructor 
public class CustomUserDetailsService implements UserDetailsService {
  
  private final MemberRepository memberRepository;

  @Override 
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

    Optional<Member> result = memberRepository.findById(email);
    if(result.isEmpty()) {
      throw new UsernameNotFoundException("없는 사용자");
    }

    Member member = result.get();

    MemberDTO memberDTO = new MemberDTO(
      member.getEmail(),
      member.getPw(),
      member.getNickname(),
      member.getMemberRoleList().stream().map((memberRole)->memberRole.name()).collect(Collectors.toList())
    );

    return memberDTO;
  }
}

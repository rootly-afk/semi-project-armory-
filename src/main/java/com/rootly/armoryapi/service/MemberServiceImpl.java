package com.rootly.armoryapi.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rootly.armoryapi.dto.MemberRegisterDTO;
import com.rootly.armoryapi.entity.Member;
import com.rootly.armoryapi.entity.MemberRole;
import com.rootly.armoryapi.exception.CustomException;
import com.rootly.armoryapi.repository.MemberRepository;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service 
@Transactional 
@RequiredArgsConstructor 
public class MemberServiceImpl implements MemberService {
  
  private final MemberRepository memberRepository;
  private final PasswordEncoder passwordEncoder;

  public void register(MemberRegisterDTO memberRegisterDTO) {

    String email = memberRegisterDTO.getEmail();
    String pw = memberRegisterDTO.getPw();
    String pwCheck = memberRegisterDTO.getPwCheck();
    String nickname = memberRegisterDTO.getNickname();

    checkFormat(email, pw, nickname);

    if(memberRepository.existsById(email)) {
      throw new CustomException("ACCOUNT_EXIST", HttpServletResponse.SC_CONFLICT);
    }

    if(!pw.equals(pwCheck)) {
      throw new CustomException("PASSWORD_MISMATCH", HttpServletResponse.SC_BAD_REQUEST);
    }

    addMember(email, pw, nickname);
  }

  private void checkFormat(String email, String pw, String nickname) {
    if(email==null || email.isBlank() || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
      throw new CustomException("INVALID_FORMAT", HttpServletResponse.SC_BAD_REQUEST);
    }
    
    if(pw==null || pw.isBlank() || !pw.matches("[!-~]{8,64}")) {
      throw new CustomException("INVALID_FORMAT", HttpServletResponse.SC_BAD_REQUEST);
    }
    if(nickname==null || nickname.isBlank()) {
      throw new CustomException("INVALID_FORMAT", HttpServletResponse.SC_BAD_REQUEST);
    }
  }

  private void addMember(String email, String pw, String nickname) {
    Member member = Member
    .builder()
    .email(email)
    .pw(passwordEncoder.encode(pw))
    .nickname(nickname)
    .build();

    member.addRole(MemberRole.USER);

    memberRepository.save(member);
  }

}

package com.rootly.armoryapi.service;

import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rootly.armoryapi.dto.MemberDTO;
import com.rootly.armoryapi.entity.Member;
import com.rootly.armoryapi.exception.CustomException;
import com.rootly.armoryapi.repository.MemberRepository;
import com.rootly.armoryapi.util.JWTUtil;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service 
@Transactional 
@RequiredArgsConstructor 
@Log4j2 
public class RefreshTokenServiceImpl implements RefreshTokenService {
  
  private final MemberRepository memberRepository;
  private final JWTUtil jwtUtil;

  public Map<String, String> getTokens(String authorization, String oldRefreshToken) {
    Map<String, Object> oldClaims;

    if(oldRefreshToken == null) {
      throw new CustomException("EMPTY_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }

    try {
      oldClaims = jwtUtil.validateToken(oldRefreshToken);
    }
    catch(ExpiredJwtException e) {
      throw new CustomException("EXPIRED_REFRESH_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }
    catch(JwtException e) {
      throw new CustomException("INVALID_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }

    Map<String, Object> claims = getClaimsByEmail((String) oldClaims.get("email"));

    String newRefreshToken = oldRefreshToken;
    if(!isLeftMin((Integer) oldClaims.get("exp"), 60)) {
      newRefreshToken = jwtUtil.generateToken(claims, 60 * 24);
    }

    try {
      if(authorization != null && authorization.startsWith("Bearer ")) {
        String oldAccessToken = authorization.substring(7);
        jwtUtil.validateToken(oldAccessToken);

        return Map.of("accessToken", oldAccessToken, "refreshToken", newRefreshToken);
      }
    }
    catch(JwtException e) {
      log.info("ACCESSTOKEN UNAUTHORIZED");
    }

    String newAccessToken = jwtUtil.generateToken(claims, 10);

    return Map.of("accessToken", newAccessToken, "refreshToken", newRefreshToken);
  }

  private Map<String, Object> getClaimsByEmail(String email) {
    Optional<Member> result = memberRepository.findById(email);
    if(result.isEmpty()) {
      throw new CustomException("INVALID_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }
    Member member = result.get();
    Map<String, Object> claims = new MemberDTO(
      member.getEmail(),
      member.getPw(),
      member.getNickname(),
      member.getMemberRoleList().stream().map(role->role.name()).toList())
      .getClaims();

    return claims;
  }

  private boolean isLeftMin(Integer exp, int min) {
    int leftMin = (int) ((exp * 1000L - System.currentTimeMillis()) / (60 * 1000));

    return leftMin >= min;
  }
}

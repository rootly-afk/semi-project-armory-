package com.rootly.armoryapi.service;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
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

  @Value("${com.rootly.jwt.refreshtoken.regen.min}")
  private int refreshTokenRegenMin;

  public Map<String, String> getTokens(String authorization, String oldRefreshToken) {

    Map<String, Object> oldClaims = validateRefreshToken(oldRefreshToken);

    Map<String, Object> claims = getClaimsByEmail((String) oldClaims.get("email"));

    String refreshToken = getNewOrOldRefreshToken(oldRefreshToken, oldClaims, claims);

    String accessToken = getNewOrOldAccessToken(authorization, claims);

    return Map.of("accessToken", accessToken, "refreshToken", refreshToken);
  }

  private Map<String, Object> validateRefreshToken(String refreshToken) {
    if(refreshToken == null) {
      throw new CustomException("EMPTY_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }

    try {
      return jwtUtil.validateToken(refreshToken);
    }
    catch(ExpiredJwtException e) {
      throw new CustomException("EXPIRED_REFRESH_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }
    catch(JwtException e) {
      throw new CustomException("INVALID_TOKEN", HttpServletResponse.SC_UNAUTHORIZED);
    }
  }

  private Map<String, Object> getClaimsByEmail(String email) {
    Member member = memberRepository.findById(email)
    .orElseThrow(()->new CustomException("INVALID_TOKEN", HttpServletResponse.SC_UNAUTHORIZED));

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

  private String getNewOrOldRefreshToken(String refreshToken, Map<String, Object> oldClaims, Map<String, Object> claims) {
    if(!isLeftMin((Integer) oldClaims.get("exp"), refreshTokenRegenMin)) {
      return jwtUtil.generateToken(claims, jwtUtil.getRefreshMin());
    }
    return refreshToken;
  }

  private String getNewOrOldAccessToken(String authorization, Map<String, Object> claims) {
  try {
    if(authorization != null && authorization.startsWith("Bearer ")) {
      String oldAccessToken = authorization.substring(7);
      jwtUtil.validateToken(oldAccessToken);

      return oldAccessToken;
    }
  }
  catch(JwtException e) {
    log.info("ACCESSTOKEN UNAUTHORIZED");
  }

  return jwtUtil.generateToken(claims, jwtUtil.getAccessMin());
  }
}

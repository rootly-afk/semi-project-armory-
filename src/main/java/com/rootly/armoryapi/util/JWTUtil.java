package com.rootly.armoryapi.util;

import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component 
public class JWTUtil {
  
  @Value ("${com.rootly.jwt.key}")
  private String key;

  @Value ("${com.rootly.jwt.accesstoken.available.min}")
  private int defaultAccessTokenAvailableMin;

  @Value ("${com.rootly.jwt.refreshtoken.available.min}")
  private int defaultRefreshTokenAvailableMin;

  public int getAccessMin() {
    return defaultAccessTokenAvailableMin;
  }

  public int getRefreshMin() {
    return defaultRefreshTokenAvailableMin;
  }

  public String generateToken(Map<String, Object> valueMap, int availableMin) {
    SecretKey secretKey = null;

    secretKey = Keys.hmacShaKeyFor(this.key.getBytes(StandardCharsets.UTF_8));

    String jwtStr = Jwts.builder()
    .setHeader(Map.of("typ", "JWT"))
    .setClaims(valueMap)
    .setIssuedAt(Date.from(ZonedDateTime.now().toInstant()))
    .setExpiration(Date.from(ZonedDateTime.now().plusMinutes(availableMin).toInstant()))
    .signWith(secretKey)
    .compact();

    return jwtStr;
  }

  public Map<String, Object> validateToken(String token) {
    SecretKey secretKey = Keys.hmacShaKeyFor(this.key.getBytes(StandardCharsets.UTF_8));

    Map<String, Object> claims = Jwts
    .parserBuilder()
    .setSigningKey(secretKey)
    .build()
    .parseClaimsJws(token)
    .getBody();

    return claims;
  }


}

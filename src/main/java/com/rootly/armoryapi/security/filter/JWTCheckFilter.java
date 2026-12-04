package com.rootly.armoryapi.security.filter;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.google.gson.Gson;
import com.rootly.armoryapi.dto.MemberDTO;
import com.rootly.armoryapi.util.JWTUtil;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2 
@RequiredArgsConstructor 
public class JWTCheckFilter extends OncePerRequestFilter {

  private final JWTUtil jwtUtil;

  @Override 
  protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {

    log.info("요청 주소 확인 " + request.getRequestURI());

    if
    (
      request.getRequestURI().startsWith("/api/member") || 
      request.getRequestURI().startsWith("/api/refresh")
    ) {
        return true;
      }

    if(request.getMethod().equals("OPTIONS")) {
      return true;
    }

    return false;
  }

  private void exceptionResponse(HttpServletResponse response, int status, String code) throws IOException {

    Gson gson = new Gson();

    response.setContentType("application/json; charset=UTF-8");
    response.setStatus(status);
    PrintWriter printWriter = response.getWriter();
    printWriter.println(gson.toJson(Map.of("error", code))); 
    printWriter.close();
  }

  @Override 
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

    String authorizationContent = request.getHeader("Authorization");

    if(authorizationContent==null) {
      exceptionResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "EMPTY_TOKEN");
      return;
    }

    try {
      if(!authorizationContent.startsWith("Bearer ")) {
        throw new JwtException("Not Exists Bearer");
      }


      String accessToken = authorizationContent.substring(7);

      Map<String, Object> claims = jwtUtil.validateToken(accessToken);

      @SuppressWarnings("unchecked")
      MemberDTO memberDTO =
      new MemberDTO(
        (String) claims.get("email"),
        "",
        (String) claims.get("nickname"),
        (List<String>) claims.get("roleNames"));

      UsernamePasswordAuthenticationToken authentication =
        new UsernamePasswordAuthenticationToken(memberDTO, "", memberDTO.getAuthorities());
      SecurityContext context = SecurityContextHolder.createEmptyContext();
      context.setAuthentication(authentication);
      SecurityContextHolder.setContext(context);
    }
    catch(ExpiredJwtException e) {
      exceptionResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "EXPIRED_ACCESS_TOKEN");
      return;
    }
    catch(JwtException e) {
      exceptionResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "INVALID_TOKEN");
      return;
    }
    catch(Exception e) {
      log.info("JWTCheckFilter Error: {}", e.getMessage());
      exceptionResponse(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "ERROR");
      return;
    }

    filterChain.doFilter(request, response);

  }
}

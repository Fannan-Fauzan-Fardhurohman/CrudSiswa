package com.dimbing.ApiStudent.utils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  private static final String HEADER = "Authorization";
  private static final String PREFIX = "Bearer ";

  private final JwtService jwtService;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    String header = request.getHeader(HEADER);

    // cek get authentication == null supaya ini tidak menimpa authentication yang munkn di set filter sebelumnya di chain yang sama
    if(header != null && header.startsWith(PREFIX) && SecurityContextHolder.getContext().getAuthentication() == null){
      String token = header.substring(PREFIX.length());
      try{
        String username = jwtService.extractUsername(token);
        String role = jwtService.extractRole(token);
        var authentication = new UsernamePasswordAuthenticationToken(
                username, null, AuthorityUtils.createAuthorityList("ROLE_" + role)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
      }catch (Exception e){
        // kena error 401 -> unauthorize (belom login)
        // kena error 403 -> forbidden (gak punya akses)
        SecurityContextHolder.clearContext();
      }
    }
    filterChain.doFilter(request, response);
  }
}

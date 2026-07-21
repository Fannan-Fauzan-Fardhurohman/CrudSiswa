package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.request.LoginRequest;
import com.dimbing.ApiStudent.dto.response.LoginResponse;
import com.dimbing.ApiStudent.entity.Akun;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.repository.AkunRepository;
import com.dimbing.ApiStudent.repository.SiswaRepository;
import com.dimbing.ApiStudent.service.AuthService;
import com.dimbing.ApiStudent.utils.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {
  private final AuthenticationManager authenticationManager;
  private final AkunRepository akunRepository;
  private final JwtService jwtService;
  private final SiswaRepository  siswaRepository;

  @Override
  public LoginResponse login(LoginRequest request) {
    var authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
    );

    String role = authentication.getAuthorities().stream()
            .findFirst()
            .map(GrantedAuthority::getAuthority)
            .map(authority -> authority.replaceFirst("^ROLE_", ""))
            .orElseThrow();

    Akun akun = akunRepository.findByUsername(authentication.getName()).orElseThrow();
    String token = jwtService.generateToken(authentication.getName(), role, buildExtraClaims(akun));
    return LoginResponse.builder()
            .token(token)
            .tokenType("Bearer")
            .expiresInMs(jwtService.getExpirationMs())
            .username(authentication.getName())
            .role(role)
            .build();
  }

  private Map<String, Object> buildExtraClaims(Akun akun) {
    Map<String, Object> claims = new HashMap<>();
    claims.put("id", akun.getId());
    claims.put("username", akun.getUsername());
    if(akun.getSiswa() != null){
      Siswa siswa = akun.getSiswa();
      claims.put("siswaId", siswa.getId());
      claims.put("kelasId", siswa.getKelas().getId());
      claims.put("namaKelas", siswa.getKelas().getNamaKelas());
    }
    return claims;
  }
}

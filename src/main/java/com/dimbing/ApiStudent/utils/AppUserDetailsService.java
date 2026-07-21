package com.dimbing.ApiStudent.utils;

import com.dimbing.ApiStudent.entity.Akun;
import com.dimbing.ApiStudent.repository.AkunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {
  private final AkunRepository akunRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Akun akun = akunRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Akun dengan username: " + username + " tidak ditemukan"));

    return User.builder()
            .username(akun.getUsername())
            .password(akun.getPassword())
            .disabled(!akun.isEnabled())
            .authorities("ROLE_" + akun.getRole().name())
            .build();
  }
}

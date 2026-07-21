package com.dimbing.ApiStudent.security;

import com.dimbing.ApiStudent.entity.Akun;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.enumiration.Role;
import com.dimbing.ApiStudent.repository.AkunRepository;
import com.dimbing.ApiStudent.repository.SiswaRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Order;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@RequiredArgsConstructor
public class SecurityDataSeeder implements CommandLineRunner {
  private final AkunRepository akunRepository;
  private final PasswordEncoder passwordEncoder;
  private final SiswaRepository siswaRepository;

  @Override
  public void run(String... args) throws Exception {
    seedAkun("admin", "admin123", Role.ADMIN, null);
    seedAkun("guru", "guru123", Role.GURU, null);

    Siswa andi = siswaRepository.findByNis("2026001").orElse(null);
    seedAkun("siswa", "siswa123", Role.SISWA, andi);

  }

  private void seedAkun(String username, String rawPassword, Role role, Siswa siswa) {
    if (akunRepository.findByUsername(username).isEmpty()) {
      akunRepository.save(Akun.builder()
              .username(username)
              .password(passwordEncoder.encode(rawPassword))
              .role(role)
              .siswa(siswa)
              .enabled(true)
              .build());
    }
  }
}

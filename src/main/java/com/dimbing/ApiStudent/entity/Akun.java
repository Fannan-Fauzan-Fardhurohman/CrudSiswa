package com.dimbing.ApiStudent.entity;


import com.dimbing.ApiStudent.enumiration.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "akun")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Akun {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "username", nullable = false, length = 100)
  private String username;

  @Column(name = "password", nullable = false, length = 100)
  private String password;


  @Enumerated(EnumType.STRING)
  @Column(name = "role", nullable = false, length = 20)
  private Role role;

  @Builder.Default
  @Column(name = "enabled", nullable = false)
  private boolean enabled = true;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "siswa_id")
  private Siswa siswa;
}

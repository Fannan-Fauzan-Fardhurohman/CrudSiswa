package com.dimbing.ApiStudent.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "siswa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Siswa {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "nis", nullable = false, unique = true, length = 20)
  private String nis;

  @Column(name = "nama", nullable = false, length = 100)
  private String nama;

  @Column(name = "email", nullable = false, unique = true, length = 100)
  private String email;

  @Column(name = "tanggal_lahir", nullable = false)
  private LocalDate tanggalLahir;

  /// N+1
 // --> Many to One
  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "kelas_id", nullable = false)
  private Kelas kelas;

}

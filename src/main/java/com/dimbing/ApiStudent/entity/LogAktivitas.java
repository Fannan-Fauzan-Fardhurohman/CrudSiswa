package com.dimbing.ApiStudent.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "log_aktivitas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LogAktivitas {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "aksi", nullable = false, length = 50)
  private String aksi;
  @Column(name = "keterangan", nullable = false, length = 255)
  private String keterangan;
  @Column(name = "waktu", nullable = false)
  private Instant waktu;
}

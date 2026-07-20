package com.dimbing.ApiStudent.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "nilai", uniqueConstraints = @UniqueConstraint(
        columnNames = {"siswa_id", "mapel_id", "semester"}
))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Nilai {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "siswa_id", nullable = false)
  private Siswa siswa;

  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "mapel_id", nullable = false)
  private MataPelajaran mapel;

  @Column(name = "nilai", nullable = false)
  private Double nilai;

  @Column(name = "semester", nullable = false, length = 30)
  private String semester;
  
  @Version
  @Column(name = "version", nullable = false)
  private Long version;
}

package com.dimbing.ApiStudent.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mata_pelajaran")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MataPelajaran {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "kode_mapel", nullable = false, unique = true, length = 20)
  private String kodeMapel;

  @Column(name = "nama_mapel", nullable = false, length = 100)
  private String namaMapel;

  @Column(name = "sks", nullable = false)
  private Integer sks;

  // --> one to many
  @Builder.Default
  @ToString.Exclude
  @OneToMany(mappedBy = "mapel", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Nilai> nilaiList = new ArrayList<>();
}

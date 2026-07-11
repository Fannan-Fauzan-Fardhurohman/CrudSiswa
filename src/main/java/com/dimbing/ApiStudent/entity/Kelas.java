package com.dimbing.ApiStudent.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "kelas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Kelas {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "nama_kelas", nullable = false, length = 50)
  private String namaKelas;

  @Column(name = "tingkat", nullable = false, length = 100)
  private String tingkat;

  @Column(name = "wali_kelas", nullable = false, length = 100)
  private String waliKelas;

  // --> One To Many
  @Builder.Default
  @ToString.Exclude
  @OneToMany(mappedBy = "kelas", cascade = CascadeType.ALL, orphanRemoval = false)
  private List<Siswa> siswaList = new ArrayList<>();
}

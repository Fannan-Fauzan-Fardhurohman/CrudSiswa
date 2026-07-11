package com.dimbing.ApiStudent.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SiswaResponse {
  private Long id;
  private String nis;
  private String nama;
  private String email;
  private LocalDate tanggalLahir;
  private Long kelasId;
  private String namaKelas;
}

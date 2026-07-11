package com.dimbing.ApiStudent.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SiswaDetailResponse {
  private Long id;
  private String nis;
  private  String nama;
  private String email;
  private LocalDate tanggalLahir;
  private KelasResponse kelas;
  private List<NilaiResponse> nilaiList;
  private Double rataRata;
}

package com.dimbing.ApiStudent.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KelasResponse {
  private Long id;
  private String namaKelas;
  private String tingkat;
  private String waliKelas;
  private int jumlahSiswa;
}

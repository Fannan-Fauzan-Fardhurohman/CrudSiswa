package com.dimbing.ApiStudent.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KelasRequest {
  @NotBlank(message = "namaKelas wajib diisi")
  private String namaKelas;

  @NotBlank(message = "tingkat wajib diisi")
  private String tingkat;

  @NotBlank(message = "walikelas wajib diisi")
  private String waliKelas;
}

package com.dimbing.ApiStudent.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SiswaRequest {
  @NotBlank(message = "nis wajib diisi")
  private String nis;

  @NotBlank(message = "nama wajib diisi")
  private String nama;

  @NotBlank(message = "email wajib diisi")
  private String email;

//  @NotBlank(message = "tanggal lahir wajib diisi")
  @Past(message = "tanggal lahir harus tanggal di masa lalu")
  private LocalDate tanggalLahir;

  @NotNull(message = "kelasId wajib diisi")
  private Long kelasId;

  private Long version;

}

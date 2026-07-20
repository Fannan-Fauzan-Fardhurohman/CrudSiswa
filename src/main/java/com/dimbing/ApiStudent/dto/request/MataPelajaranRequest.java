package com.dimbing.ApiStudent.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MataPelajaranRequest {
  @NotBlank(message = "kodeMapel wajib diisi")
  private String kodeMapel;

  @NotBlank(message = "namaMapel wajib diisi")
  private String namaMapel;

  @NotNull(message = "sks wajib diisi")
  private Integer sks;

}

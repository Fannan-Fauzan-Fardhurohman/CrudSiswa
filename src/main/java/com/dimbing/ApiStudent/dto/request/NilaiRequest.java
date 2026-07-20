package com.dimbing.ApiStudent.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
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
public class NilaiRequest {
  @NotNull(message = "siswaId wajib diisi")
  private Long siswaId;

  @NotNull(message = "mapelId wajib diisi")
  private Long mapelId;

  @NotNull(message = "nilai wajib diisi")
  @DecimalMin(value = "0.0", message = "nilai minimal 0")
  @DecimalMax(value = "100.0",message = "nilai maksimal 100")
  private Double nilai;

  @NotBlank(message = "semester wajib diisi")
  private String semester;

  private Long version;
}

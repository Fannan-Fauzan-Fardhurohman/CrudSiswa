package com.dimbing.ApiStudent.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RataRataNilaiResponse {
  private Long siswaId;
  private String namaSiswa;
  private String semester;
  private Double rataRata;
}

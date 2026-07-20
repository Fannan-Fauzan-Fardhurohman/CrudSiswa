package com.dimbing.ApiStudent.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MataPelajaranResponse {
  private Long id;
  private String kodeMapel;
  private String namaMapel;
  private Integer sks;
}

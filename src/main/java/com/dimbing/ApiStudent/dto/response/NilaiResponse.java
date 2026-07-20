package com.dimbing.ApiStudent.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NilaiResponse {
  private Long id;
  private Long siswaId;
  private String namaSiswa;
  private Long mapelId;
  private String namaMapel;
  private Double nilai;
  private String semester;
  private Long version;
}

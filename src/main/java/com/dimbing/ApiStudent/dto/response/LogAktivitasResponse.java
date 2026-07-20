package com.dimbing.ApiStudent.dto.response;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LogAktivitasResponse {
  private Long id;
  private String aksi;
  private String keterangan;
  private Instant waktu;
}

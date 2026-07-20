package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.response.LogAktivitasResponse;
import com.dimbing.ApiStudent.entity.LogAktivitas;
import com.dimbing.ApiStudent.repository.LogAktivitasRepository;
import com.dimbing.ApiStudent.service.LogAktivitasService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LogAktivitasServiceImpl implements LogAktivitasService {
  private final LogAktivitasRepository logAktivitasRepository;

  @Override
  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void catat(String aksi, String keterangan) {
    logAktivitasRepository.save(LogAktivitas
            .builder()
            .aksi(aksi)
            .keterangan(keterangan)
            .waktu(Instant.now())
            .build());
  }

  @Override
  @Transactional(readOnly = true)
  public List<LogAktivitasResponse> getAll() {
    return logAktivitasRepository.findAllByOrderByWaktuDesc().stream()
            .map(log -> LogAktivitasResponse.builder()
                    .id(log.getId())
                    .aksi(log.getAksi())
                    .keterangan(log.getKeterangan())
                    .waktu(log.getWaktu())
                    .build())
            .toList();
  }
}

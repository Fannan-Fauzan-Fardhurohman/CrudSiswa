package com.dimbing.ApiStudent.service;


import com.dimbing.ApiStudent.dto.response.LogAktivitasResponse;

import java.util.List;

public interface LogAktivitasService {

  // mencatat satu per satu baris dalam transaksi
  void catat(String aksi, String keterangan);
  List<LogAktivitasResponse> getAll();
}


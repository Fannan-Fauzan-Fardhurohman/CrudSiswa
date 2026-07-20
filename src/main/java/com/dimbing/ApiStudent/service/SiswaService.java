package com.dimbing.ApiStudent.service;

import com.dimbing.ApiStudent.dto.request.SiswaRequest;
import com.dimbing.ApiStudent.dto.response.SiswaDetailResponse;
import com.dimbing.ApiStudent.dto.response.SiswaResponse;

import java.util.List;

public interface SiswaService {
  SiswaResponse create(SiswaRequest request);

  SiswaResponse update(Long id, SiswaRequest request);
  SiswaResponse patch(Long id, SiswaRequest request);

  SiswaResponse getById(Long id);

  SiswaDetailResponse getDetailById(Long id);

  List<SiswaResponse> getAll(); // --> n+1 query

  List<SiswaResponse> getAllOptimized(); // ->> join fetch

  List<SiswaResponse> getByKelasId(Long kelasId);

  List<SiswaResponse> search(String keyword);

  List<SiswaResponse> getByWaliKelas(String waliKelas);

  List<SiswaResponse> findAll(Long kelasId, String keyword, String waliKelas);

  void delete(Long id);
  void hardDelete(Long id);

  SiswaResponse restore(Long id);
}

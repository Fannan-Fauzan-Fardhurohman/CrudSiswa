package com.dimbing.ApiStudent.service;

import com.dimbing.ApiStudent.dto.request.NilaiRequest;
import com.dimbing.ApiStudent.dto.response.NilaiResponse;
import com.dimbing.ApiStudent.dto.response.RataRataNilaiResponse;

import java.util.List;
import java.util.Map;

public interface NilaiService {
  NilaiResponse create(NilaiRequest request);
  NilaiResponse createBulk(NilaiRequest request);
  NilaiResponse update(Long id, NilaiRequest request);
  NilaiResponse tambahPoin(Long id);
  List<NilaiResponse> getBySiswaId(Long siswaId);
  Double getRataRataBySiswaId(Long siswaId);
  List<RataRataNilaiResponse> getRekapPerSemester(String semester);
  List<Map<String,Object>> getRekapNativeBySemester(String semester);
  List<Map<String,Object>> getRataRataPerKelas();
  void delete(Long id);
}

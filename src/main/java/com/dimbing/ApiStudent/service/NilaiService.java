package com.dimbing.ApiStudent.service;

import com.dimbing.ApiStudent.dto.request.NilaiRequest;
import com.dimbing.ApiStudent.dto.response.NilaiResponse;

import java.util.List;
import java.util.Map;

public interface NilaiService {
  NilaiResponse create(NilaiRequest request);
  NilaiResponse update(Long id, NilaiRequest request);
  List<NilaiResponse> getBySiswaId(Long siswaId);
  Double getRataRataBySiswaId(Long siswaId);
  List<Map<String,Object>> getRataRataPerKelas();
}

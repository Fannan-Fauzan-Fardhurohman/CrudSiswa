package com.dimbing.ApiStudent.service;

import com.dimbing.ApiStudent.dto.request.KelasRequest;
import com.dimbing.ApiStudent.dto.response.KelasResponse;

import java.util.List;

public interface KelasService {

  KelasResponse create(KelasRequest request);
  KelasResponse update(Long id, KelasRequest request);
  KelasResponse getById(Long id);
  List<KelasResponse> getAll(); // -> n+1
  List<KelasResponse> getByTingkat(String tingkat);
  List<KelasResponse> findAll(String tingkat); // ->> optimize
  void delete(Long id);
}

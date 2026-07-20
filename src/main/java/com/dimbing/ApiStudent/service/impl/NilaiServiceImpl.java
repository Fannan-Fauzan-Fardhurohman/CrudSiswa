package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.request.NilaiRequest;
import com.dimbing.ApiStudent.dto.response.NilaiResponse;
import com.dimbing.ApiStudent.dto.response.RataRataNilaiResponse;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.exception.ResourceNotFoundException;
import com.dimbing.ApiStudent.repository.NilaiRepository;
import com.dimbing.ApiStudent.repository.SiswaRepository;
import com.dimbing.ApiStudent.service.NilaiService;
import com.dimbing.ApiStudent.validation.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class NilaiServiceImpl implements NilaiService {
  private final NilaiRepository nilaiRepository;
  private final SiswaRepository siswaRepository;
  private final RequestValidator requestValidator;


  @Override
  public NilaiResponse create(NilaiRequest request) {
    requestValidator.validate(request);
    Siswa siswa = siswaRepository.findById(request.getSiswaId()).orElseThrow(() -> ResourceNotFoundException.of("Siswa", request.getSiswaId()));
    // matpel
    
    return null;
  }

  @Override
  public NilaiResponse createBulk(NilaiRequest request) {
    return null;
  }

  @Override
  public NilaiResponse update(Long id, NilaiRequest request) {
    return null;
  }

  @Override
  public NilaiResponse tambahPoin(Long id) {
    return null;
  }

  @Override
  public List<NilaiResponse> getBySiswaId(Long siswaId) {
    return List.of();
  }

  @Override
  public Double getRataRataBySiswaId(Long siswaId) {
    return 0.0;
  }

  @Override
  public List<RataRataNilaiResponse> getRekapPerSemester(String semester) {
    return List.of();
  }

  @Override
  public List<Map<String, Object>> getRekapNativeBySemester(String semester) {
    return List.of();
  }

  @Override
  public List<Map<String, Object>> getRataRataPerKelas() {
    return List.of();
  }

  @Override
  public void delete(Long id) {

  }
}

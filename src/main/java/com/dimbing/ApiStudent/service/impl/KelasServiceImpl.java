package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.request.KelasRequest;
import com.dimbing.ApiStudent.dto.response.KelasResponse;
import com.dimbing.ApiStudent.entity.Kelas;
import com.dimbing.ApiStudent.exception.DuplicateResourceException;
import com.dimbing.ApiStudent.exception.ResourceNotFoundException;
import com.dimbing.ApiStudent.repository.KelasRepository;
import com.dimbing.ApiStudent.service.KelasService;
import com.dimbing.ApiStudent.validation.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class KelasServiceImpl implements KelasService {
  private final KelasRepository kelasRepository;
  private final RequestValidator requestValidator;

  @Override
  public KelasResponse create(KelasRequest request) {
    requestValidator.validate(request);
    if(kelasRepository.existsByNamaKelas(request.getNamaKelas())) {
      throw new DuplicateResourceException("Kelas dengan nama " + request.getNamaKelas() + " sudah ada");
    }
    Kelas kelas = Kelas.builder()
            .namaKelas(request.getNamaKelas())
            .tingkat(request.getTingkat())
            .waliKelas(request.getWaliKelas())
            .build();
    return toResponse(kelasRepository.save(kelas));
  }

  private KelasResponse toResponse(Kelas kelas) {
      return KelasResponse.builder()
              .id(kelas.getId())
              .namaKelas(kelas.getNamaKelas())
              .waliKelas(kelas.getWaliKelas())
              .tingkat(kelas.getTingkat())
              .jumlahSiswa(kelas.getSiswaList() != null ? kelas.getSiswaList().size() : 0)
              .build();
  }

  @Override
  public KelasResponse update(Long id, KelasRequest request) {
    requestValidator.validate(request);
    Kelas kelas = findEntityById(id);
    kelas.setNamaKelas(request.getNamaKelas());
    kelas.setTingkat(request.getTingkat());
    kelas.setWaliKelas(request.getWaliKelas());
    return toResponse(kelasRepository.save(kelas));
  }

  @Override
  @Transactional(readOnly = true)
  public KelasResponse getById(Long id) {
    return toResponse(findEntityById(id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<KelasResponse> getAll() {
    // n+1 query?????
    return kelasRepository.findAll().stream().map(this::toResponse).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<KelasResponse> getByTingkat(String tingkat) {
    return kelasRepository.findByTingkat(tingkat).stream().map(this::toResponse).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<KelasResponse> findAll(String tingkat) {
    if(tingkat != null && !tingkat.isBlank()){
      return getByTingkat(tingkat);
    }
    return getAll();
  }

  @Override
  public void delete(Long id) {
    Kelas kelas = findEntityById(id);
    kelasRepository.delete(kelas);
  }

  private Kelas findEntityById(Long id) {
    return kelasRepository.findById(id)
            .orElseThrow(() -> ResourceNotFoundException.of("Kelas", id));
  }
}

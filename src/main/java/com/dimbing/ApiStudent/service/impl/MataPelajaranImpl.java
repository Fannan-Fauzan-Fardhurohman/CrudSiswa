package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.request.MataPelajaranRequest;
import com.dimbing.ApiStudent.dto.response.MataPelajaranResponse;
import com.dimbing.ApiStudent.entity.MataPelajaran;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.exception.DuplicateResourceException;
import com.dimbing.ApiStudent.exception.ResourceNotFoundException;
import com.dimbing.ApiStudent.repository.MataPelajaranRepository;
import com.dimbing.ApiStudent.service.MataPelajaranService;
import com.dimbing.ApiStudent.validation.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MataPelajaranImpl implements MataPelajaranService {
  private final MataPelajaranRepository mataPelajaranRepository;
  private final RequestValidator requestValidator;

  @Override
  public MataPelajaranResponse create(MataPelajaranRequest request) {
    requestValidator.validate(request);
    if (mataPelajaranRepository.existsByKodeMapel(request.getKodeMapel())) {
      throw new DuplicateResourceException("MataPelajaran dengan kode " + request.getKodeMapel() + " sudah ada");
    }
    MataPelajaran mataPelajaran = MataPelajaran.builder()
            .kodeMapel(request.getKodeMapel())
            .namaMapel(request.getNamaMapel())
            .sks(request.getSks())
            .build();
    return toResponse(mataPelajaranRepository.save(mataPelajaran));
  }

  private MataPelajaranResponse toResponse(MataPelajaran save) {
    return MataPelajaranResponse.builder()
            .id(save.getId())
            .kodeMapel(save.getKodeMapel())
            .namaMapel(save.getNamaMapel())
            .sks(save.getSks())
            .build();

  }


  // PUT
  @Override
  public MataPelajaranResponse update(Long id, MataPelajaranRequest request) {
    requestValidator.validate(request);
    MataPelajaran mapel = findEntityById(id);
    mapel.setKodeMapel(request.getKodeMapel());
    mapel.setNamaMapel(request.getNamaMapel());
    mapel.setSks(request.getSks());
    return toResponse(mataPelajaranRepository.save(mapel));
  }

  @Override
  @Transactional(readOnly = true)
  public MataPelajaranResponse getById(Long id) {
    return toResponse(mataPelajaranRepository.findById(id).get());
  }

  @Override
  @Transactional(readOnly = true)
  public List<MataPelajaranResponse> getAll() {
    return mataPelajaranRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<MataPelajaranResponse> getBelumDinilai() {
    return mataPelajaranRepository.findMapelBelumDinilai().stream().map(this::toResponse).toList();
  }

  @Override
  public void delete(Long id) {
    MataPelajaran mapel = findEntityById(id);
    mataPelajaranRepository.delete(mapel);
  }

  private MataPelajaran findEntityById(Long id) {
    return mataPelajaranRepository.findById(id)
            .orElseThrow(() -> ResourceNotFoundException.of("MataPelajaran", id));
  }
}

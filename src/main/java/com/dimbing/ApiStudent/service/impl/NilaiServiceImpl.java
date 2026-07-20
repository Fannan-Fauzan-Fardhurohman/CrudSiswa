package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.request.NilaiRequest;
import com.dimbing.ApiStudent.dto.response.NilaiResponse;
import com.dimbing.ApiStudent.dto.response.RataRataNilaiResponse;
import com.dimbing.ApiStudent.entity.MataPelajaran;
import com.dimbing.ApiStudent.entity.Nilai;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.exception.DuplicateResourceException;
import com.dimbing.ApiStudent.exception.ResourceNotFoundException;
import com.dimbing.ApiStudent.repository.MataPelajaranRepository;
import com.dimbing.ApiStudent.repository.NilaiRepository;
import com.dimbing.ApiStudent.repository.SiswaRepository;
import com.dimbing.ApiStudent.service.LogAktivitasService;
import com.dimbing.ApiStudent.service.NilaiService;
import com.dimbing.ApiStudent.validation.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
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
  private final MataPelajaranRepository mataPelajaranRepository;
  private final RequestValidator requestValidator;
  private final LogAktivitasService logAktivitasService;


  @Override
  public NilaiResponse create(NilaiRequest request) {
    requestValidator.validate(request);
    Siswa siswa = siswaRepository.findById(request.getSiswaId()).orElseThrow(() -> ResourceNotFoundException.of("Siswa", request.getSiswaId()));
    // matpel
    MataPelajaran mataPelajaran = mataPelajaranRepository.findById(request.getMapelId())
            .orElseThrow(() -> ResourceNotFoundException.of("Mapel", request.getMapelId()));

    if (nilaiRepository.existsBySiswaIdAndMapelIdAndSemester(
            request.getSiswaId(), request.getMapelId(), request.getSemester()
    )) {
      throw new DuplicateResourceException("Nilai untuk siswa ini sudah ada");
    }
    Nilai nilai = Nilai.builder()
            .siswa(siswa)
            .mapel(mataPelajaran)
            .nilai(request.getNilai())
            .semester(request.getSemester())
            .build();
    Nilai save = nilaiRepository.save(nilai);
    logAktivitasService.catat("CREATE", "Nilai berhasil dibuat untuk siswa: " + siswa.getNama() + ", mapel: " + mataPelajaran.getNamaMapel() + ", semester: " + request.getSemester());
    return toResponse(save);
  }

  @Override
  public NilaiResponse createBulk(NilaiRequest request) {
    return null;
  }

  @Override
  public NilaiResponse update(Long id, NilaiRequest request) {
    requestValidator.validate(request);
    Nilai nilai = nilaiRepository.findById(id).orElseThrow(() -> ResourceNotFoundException.of("Nilai", id));

    if (request.getVersion() != null && !request.getVersion().equals(nilai.getVersion())) {
      throw new ObjectOptimisticLockingFailureException(Nilai.class, id);
    }

    boolean kombinasiBerubah = !nilai.getSiswa().getId().equals(request.getSiswaId())
            || !nilai.getMapel().getId().equals(request.getMapelId())
            || !nilai.getSemester().equals(request.getSemester());
    if (kombinasiBerubah && nilaiRepository.existsBySiswaIdAndMapelIdAndSemester(request.getSiswaId(), request.getMapelId(), request.getSemester())) {
      throw new DuplicateResourceException("Nilai untuk siswa ini sudah ada pada mata pelajaran dan semester tersebut");
    }
    if (!nilai.getSiswa().getId().equals(request.getSiswaId())) {
      Siswa siswa = siswaRepository.findById(request.getSiswaId()).orElseThrow(() -> ResourceNotFoundException.of("Siswa", request.getSiswaId()));
      nilai.setSiswa(siswa);
    }
    if (!nilai.getMapel().getId().equals(request.getMapelId())) {
      MataPelajaran mataPelajaran = mataPelajaranRepository.findById(request.getMapelId()).orElseThrow(() -> ResourceNotFoundException.of("MataPelajaran", request.getMapelId()));
      nilai.setMapel(mataPelajaran);
    }
    nilai.setNilai(request.getNilai());
    nilai.setSemester(request.getSemester());
    Nilai save = nilaiRepository.saveAndFlush(nilai);
    logAktivitasService.catat("UPDATE", "Nilai berhasil diperbarui untuk siswa: " + nilai.getSiswa().getNama() + ", mapel: " + nilai.getMapel().getNamaMapel() + ", semester: " + request.getSemester());
    return toResponse(save);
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


  private NilaiResponse toResponse(Nilai nilai) {
    return NilaiResponse.builder()
            .id(nilai.getId())
            .siswaId(nilai.getSiswa().getId())
            .namaSiswa(nilai.getSiswa().getNama())
            .mapelId(nilai.getMapel().getId())
            .namaMapel(nilai.getMapel().getNamaMapel())
            .nilai(nilai.getNilai())
            .semester(nilai.getSemester())
            .version(nilai.getVersion())
            .build();
  }
}

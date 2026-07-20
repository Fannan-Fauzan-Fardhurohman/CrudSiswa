package com.dimbing.ApiStudent.service.impl;

import com.dimbing.ApiStudent.dto.request.SiswaRequest;
import com.dimbing.ApiStudent.dto.response.KelasResponse;
import com.dimbing.ApiStudent.dto.response.NilaiResponse;
import com.dimbing.ApiStudent.dto.response.SiswaDetailResponse;
import com.dimbing.ApiStudent.dto.response.SiswaResponse;
import com.dimbing.ApiStudent.entity.Kelas;
import com.dimbing.ApiStudent.entity.Siswa;
import com.dimbing.ApiStudent.exception.DuplicateResourceException;
import com.dimbing.ApiStudent.exception.ResourceNotFoundException;
import com.dimbing.ApiStudent.repository.KelasRepository;
import com.dimbing.ApiStudent.repository.NilaiRepository;
import com.dimbing.ApiStudent.repository.SiswaRepository;
import com.dimbing.ApiStudent.service.LogAktivitasService;
import com.dimbing.ApiStudent.service.SiswaService;
import com.dimbing.ApiStudent.validation.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.hibernate.bytecode.enhance.VersionMismatchException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SiswaServiceImpl implements SiswaService {
  private final SiswaRepository siswaRepository;
  private final KelasRepository kelasRepository;
  private final NilaiRepository nilaiRepository;
  private final RequestValidator requestValidator;
  private final LogAktivitasService  logAktivitasService;

  @Override
  public SiswaResponse create(SiswaRequest request) {
    requestValidator.validate(request);
    if (siswaRepository.existsByEmail(request.getEmail())) {
      throw new DuplicateResourceException("Siswa dengan email " + request.getEmail() + " sudah ada");
    }

    Kelas kelas = kelasRepository.findById(request.getKelasId())
            .orElseThrow(() -> ResourceNotFoundException.of("Kelas", request.getKelasId()));

    Siswa siswa = Siswa.builder()
            .nis(request.getNis())
            .nama(request.getNama())
            .email(request.getEmail())
            .tanggalLahir(request.getTanggalLahir())
            .kelas(kelas)
            .build();
    logAktivitasService.catat("CREATE_SISWA", "Siswa id ="+ siswa.getId() + " ( "+siswa.getNama() + " ) di create");
    return toResponse(siswaRepository.save(siswa));
  }


  @Override
  public SiswaResponse update(Long id, SiswaRequest request) {
    requestValidator.validate(request);
    Siswa siswa = findActiveById(id);
    if (request.getVersion() != null && !request.getVersion().equals(siswa.getVersion())) {
      throw new ObjectOptimisticLockingFailureException(Siswa.class, id);
    }
    Kelas kelas = kelasRepository.findById(request.getKelasId())
            .orElseThrow(() -> ResourceNotFoundException.of("Kelas", request.getKelasId()));

    siswa.setNis(request.getNis());
    siswa.setNama(request.getNama());
    siswa.setEmail(request.getEmail());
    siswa.setTanggalLahir(request.getTanggalLahir());
    siswa.setKelas(kelas);
    logAktivitasService.catat("UPDATE_SISWA", "Siswa id ="+ siswa.getId() + " ( "+siswa.getNama() + " ) di update");
    return toResponse(siswaRepository.saveAndFlush(siswa));
  }

  @Override
  public SiswaResponse patch(Long id, SiswaRequest request) {
    requestValidator.validate(request);
    Siswa siswa = findActiveById(id);

    if(request.getVersion() != null && !request.getVersion().equals(siswa.getVersion())) {
      throw new ObjectOptimisticLockingFailureException(Siswa.class, id);
    }

    if(request.getNis() != null){
      siswa.setNis(request.getNis());
    }

    if(request.getNama() != null){
      siswa.setNama(request.getNama());
    }

    if(request.getEmail() != null){
      siswa.setEmail(request.getEmail());
    }

    if(request.getTanggalLahir() != null){
      siswa.setTanggalLahir(request.getTanggalLahir());
    }

    if(request.getKelasId() != null){
      Kelas kelas = kelasRepository.findById(request.getKelasId())
              .orElseThrow(() -> ResourceNotFoundException.of("Kelas", request.getKelasId()));
      siswa.setKelas(kelas);
    }
    logAktivitasService.catat("PATCH_SISWA", "Siswa id ="+ siswa.getId() + " ( "+siswa.getNama() + " ) di patch");

    return toResponse(siswaRepository.saveAndFlush(siswa));
  }


  @Override
  public SiswaResponse getById(Long id) {
    return toResponse(findEntityById(id));
  }

  @Override
  public SiswaDetailResponse getDetailById(Long id) {
    Siswa siswa = findEntityById(id);
    List<NilaiResponse> nilaiList = nilaiRepository.findDetailsBySiswaId(id).stream()
            .map(nilai -> NilaiResponse.builder()
                    .id(nilai.getId())
                    .siswaId(nilai.getSiswa().getId())
                    .namaSiswa(nilai.getSiswa().getNama())
                    .mapelId(nilai.getMapel().getId())
                    .namaMapel(nilai.getMapel().getNamaMapel())
                    .nilai(nilai.getNilai())
                    .semester(nilai.getSemester())
                    .build()).toList();

    Double rataRata = nilaiRepository.findRataRataBySiswaId(id);

    return SiswaDetailResponse.builder()
            .id(siswa.getId())
            .nis(siswa.getNis())
            .nama(siswa.getNama())
            .email(siswa.getEmail())
            .tanggalLahir(siswa.getTanggalLahir())
            .kelas(KelasResponse.builder()
                    .id(siswa.getKelas().getId())
                    .namaKelas(siswa.getKelas().getNamaKelas())
                    .tingkat(siswa.getKelas().getTingkat())
                    .waliKelas(siswa.getKelas().getWaliKelas())
                    .build())
            .nilaiList(nilaiList)
            .rataRata(rataRata)
            .build();
  }

  @Override
  @Transactional(readOnly = true)
  public List<SiswaResponse> getAll() {
    // n+1 query
    return siswaRepository.findAll().stream().map(this::toResponse).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<SiswaResponse> getAllOptimized() {
    // optimized

    return siswaRepository.findAllWithKelas().stream().map(this::toResponse).toList();
  }

  @Override
  public List<SiswaResponse> getByKelasId(Long kelasId) {
    return siswaRepository.findByKelasIdAndDeletedFalse(kelasId).stream().map(this::toResponse).toList();
  }

  @Override
  public List<SiswaResponse> search(String keyword) {
    return siswaRepository.searchByName(keyword).stream().map(this::toResponse).toList();
  }

  @Override
  public List<SiswaResponse> getByWaliKelas(String waliKelas) {
    return siswaRepository.findByWaliKelasNative(waliKelas);
  }

  @Override
  public List<SiswaResponse> findAll(Long kelasId, String keyword, String waliKelas) {
    if (kelasId != null) {
      return getByKelasId(kelasId);
    } else if (keyword != null && !keyword.isBlank()) {
      return search(keyword);
    } else if (waliKelas != null && !waliKelas.isBlank()) {
      return getByWaliKelas(waliKelas);
    }
    return getAll();
  }

  // ini untuk soft delete
  @Override
  public void delete(Long id) {
    Siswa siswa = findEntityById(id);
    if (siswa.isDeleted()) {
      return; // --> gak ngelakuin apa apa
    }
    siswa.setDeleted(true);
    siswa.setDeletedAt(Instant.now());
    siswaRepository.save(siswa);
    logAktivitasService.catat("SOFT_DELETE_SISWA", "Siswa id ="+ id + " ( "+siswa.getNama() + " ) di soft delete");
  }


  // ini untuk hard delete
  @Override
  public void hardDelete(Long id) {
    Siswa siswa = findEntityById(id);
    siswaRepository.delete(siswa);
  }

  @Override
  public SiswaResponse restore(Long id) {
    Siswa siswa = findEntityById(id);
    if (!siswa.isDeleted()) {
      return toResponse(siswa);
    }
    siswa.setDeleted(false);
    siswa.setDeletedAt(null);
    Siswa hasil = siswaRepository.saveAndFlush(siswa);
    return toResponse(hasil);
  }

  private SiswaResponse toResponse(Siswa siswa) {
    return SiswaResponse.builder()
            .id(siswa.getId())
            .nis(siswa.getNis())
            .nama(siswa.getNama())
            .email(siswa.getEmail())
            .tanggalLahir(siswa.getTanggalLahir())
            .kelasId(siswa.getKelas().getId())
            .namaKelas(siswa.getKelas().getNamaKelas())
            .build();

  }

  private Siswa findEntityById(Long id) {
    return siswaRepository.findById(id)
            .orElseThrow(() -> ResourceNotFoundException.of("Siswa", id));
  }

  private Siswa findActiveById(Long id) {
    return siswaRepository.findByIdAndDeletedFalse(id)
            .orElseThrow(() -> ResourceNotFoundException.of("Siswa", id));
  }
}

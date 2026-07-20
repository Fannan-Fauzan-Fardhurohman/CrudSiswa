package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.dto.response.SiswaResponse;
import com.dimbing.ApiStudent.entity.Siswa;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SiswaRepository extends JpaRepository<Siswa, Long> {


  Optional<Siswa> findByNis(String nis);

  boolean existsByEmail(String email);

  List<Siswa> findByKelasIdAndDeletedFalse(Long kelasId);

  // ini adalah JPQL
  @Query("SELECT s from Siswa s JOIN FETCH s.kelas k where k.id = :kelasId")
  List<Siswa> findAllWithKelasByKelasId(@Param("kelasId") Long kelasId);

  @Query("SELECT s from Siswa s JOIN FETCH s.kelas")
  @EntityGraph
  List<Siswa> findAllWithKelas();


  // NATIVE QUERY
  @Query(value = "SELECT s.* from SISWA s JOIN kelas k ON s.kelas_id = k.id where k.wali_kelas = :waliKelas", nativeQuery = true)
  List<SiswaResponse> findByWaliKelasNative(@Param("walikelas") String waliKelas);

  Optional<Siswa> findByIdAndDeletedFalse(Long id);

  List<Siswa> findBydeletedTrue();

  List<Siswa> findBydeletedFalse();

  @Query("Select s from Siswa s where LOWER(s.nama) Like LOWER(CONCAT('%', :keyword, '%')) AND s.deleted=false")
  List<Siswa> searchByName(@Param("keyword") String keyword);

}

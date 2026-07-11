package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.entity.Kelas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KelasRepository extends JpaRepository<Kelas, Long> {
  // orm
  List<Kelas> findByTingkat(String tingkat);
  boolean existsByNamaKelas(String namaKelas);

  // JPQL
  @Query("SELECT k from Kelas k LEFT JOIN FETCH k.siswaList WHERE k.id = :id")
  Optional<Kelas> findByIdSiswa(@Param("id") Long id);
}

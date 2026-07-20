package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.entity.MataPelajaran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MataPelajaranRepository extends JpaRepository<MataPelajaran, Long> {

  boolean existsByKodeMapel(String kodeMapel);

  @Query("SELECT m from MataPelajaran m where m.id NOT IN(SELECT DISTINCT n.mapel.id from Nilai n)")
  List<MataPelajaran> findMapelBelumDinilai();
}

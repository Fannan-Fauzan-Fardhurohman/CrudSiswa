package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.entity.Nilai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NilaiRepository extends JpaRepository<Nilai, Long> {
  @Query("Select n FROM Nilai n JOIN FETCH n.siswa s JOIN FETCH n.mapel m WHERE s.id = :siswaId ORDER BY m.namaMapel ASC")
  List<Nilai> findDetailsBySiswaId(@Param("siswaId") Long siswaId);

  @Query("SELECT AVG(n.nilai) FROM Nilai n where n.siswa.id = :siswaId")
  Double findRataRataBySiswaId(@Param("siswaId") Long siswaId);

  boolean existsBySiswaIdAndMapelIdAndSemester(Long siswaId, Long mapelId, String semester);
}

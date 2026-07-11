package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.entity.Kelas;
import com.dimbing.ApiStudent.entity.MataPelajaran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MataPelajaranRepository extends JpaRepository<MataPelajaran, Long> {
}

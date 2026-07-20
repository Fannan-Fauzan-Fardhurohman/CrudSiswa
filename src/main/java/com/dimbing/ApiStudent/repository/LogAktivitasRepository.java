package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.entity.LogAktivitas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogAktivitasRepository extends JpaRepository<LogAktivitas, Long> {
  List<LogAktivitas> findAllByOrderByWaktuDesc();
}

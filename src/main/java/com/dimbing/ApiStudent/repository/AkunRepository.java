package com.dimbing.ApiStudent.repository;

import com.dimbing.ApiStudent.entity.Akun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AkunRepository extends JpaRepository<Akun, Long> {
  Optional<Akun> findByUsername(String username);
}

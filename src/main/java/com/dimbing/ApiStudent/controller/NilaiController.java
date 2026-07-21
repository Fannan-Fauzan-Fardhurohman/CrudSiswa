package com.dimbing.ApiStudent.controller;

import com.dimbing.ApiStudent.dto.request.NilaiRequest;
import com.dimbing.ApiStudent.dto.request.SiswaRequest;
import com.dimbing.ApiStudent.dto.response.ApiResponse;
import com.dimbing.ApiStudent.dto.response.NilaiResponse;
import com.dimbing.ApiStudent.dto.response.SiswaResponse;
import com.dimbing.ApiStudent.entity.Nilai;
import com.dimbing.ApiStudent.service.NilaiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nilai")
@RequiredArgsConstructor
public class NilaiController {
  private final NilaiService nilaiService;

  @PostMapping()
  @ResponseStatus(HttpStatus.CREATED)
  @PreAuthorize("hasAnyRole('ADMIN','GURU')")
  public ApiResponse<NilaiResponse> create(@RequestBody NilaiRequest nilaiRequest) {
    return ApiResponse.success("Nilai berhasil dibuat", nilaiService.create(nilaiRequest));
  }


  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMIN','GURU')")
  public ApiResponse<NilaiResponse> update(@PathVariable Long id, @RequestBody NilaiRequest nilaiRequest) {
    return ApiResponse.success("Nilai berhasil di update", nilaiService.update(id, nilaiRequest));
  }}

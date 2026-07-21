package com.dimbing.ApiStudent.controller;

import com.dimbing.ApiStudent.dto.request.SiswaRequest;
import com.dimbing.ApiStudent.dto.response.ApiResponse;
import com.dimbing.ApiStudent.dto.response.SiswaDetailResponse;
import com.dimbing.ApiStudent.dto.response.SiswaResponse;
import com.dimbing.ApiStudent.service.SiswaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/siswa")
@RequiredArgsConstructor
public class SiswaController {

  private final SiswaService siswaService;

  @PostMapping()
  @ResponseStatus(HttpStatus.CREATED)
  @PreAuthorize("hasRole('ADMIN')") // Hanya ADMIN yang boleh create siswa, guru cuma bisa lihat data siswa.
  public ApiResponse<SiswaResponse> create(@RequestBody SiswaRequest siswaRequest) {
    return ApiResponse.success("Siswa berhasil dibuat", siswaService.create(siswaRequest));
  }

  @GetMapping("/{id}")
  public ApiResponse<SiswaResponse> getById(@PathVariable Long id) {
    return ApiResponse.success(siswaService.getById(id));
  }

  @GetMapping
  public ApiResponse<List<SiswaResponse>> getAll(
          @RequestParam(required = false) Long kelasId,
          @RequestParam(required = false) String keyword,
          @RequestParam(required = false) String waliKelas
  ) {
    return ApiResponse.success(siswaService.findAll(kelasId, keyword, waliKelas));
  }

  @GetMapping("/optimized")
  public ApiResponse<List<SiswaResponse>> getOptimized(){
    return ApiResponse.success(siswaService.getAllOptimized());
  }

  @DeleteMapping("/{id}")
  public ApiResponse<Void> delete(@PathVariable Long id) {
    siswaService.delete(id);
    return ApiResponse.success("Siswa berhasil dihapus dengan soft delete", null);
  }

  @DeleteMapping("/hard-delete/{id}")
  public ApiResponse<Void> hardDelete(@PathVariable Long id) {
    siswaService.hardDelete(id);
    return ApiResponse.success("Siswa berhasil dihapus dengan hard delete", null);
  }

  @PatchMapping("/{id}/restore")
  public ApiResponse<SiswaResponse> restore(@PathVariable Long id){
    return ApiResponse.success("Siswa berhasil di restore", siswaService.restore(id));
  }

  @PutMapping("/{id}")
  public ApiResponse<SiswaResponse> update(@PathVariable Long id, @RequestBody SiswaRequest siswaRequest) {
    return ApiResponse.success("Siswa berhasil di update", siswaService.update(id, siswaRequest));
  }

  @PatchMapping("/{id}")
  public ApiResponse<SiswaResponse> patch(@PathVariable Long id, @RequestBody SiswaRequest siswaRequest) {
    return ApiResponse.success("Siswa berhasil di patch", siswaService.patch(id, siswaRequest));
  }

  @GetMapping("/{id}/detail")
  public ApiResponse<SiswaDetailResponse> getdetailById(@PathVariable Long id){
    return ApiResponse.success(siswaService.getDetailById(id));
  }




}

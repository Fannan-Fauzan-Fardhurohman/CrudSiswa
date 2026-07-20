package com.dimbing.ApiStudent.controller;


import com.dimbing.ApiStudent.dto.request.MataPelajaranRequest;
import com.dimbing.ApiStudent.dto.response.ApiResponse;
import com.dimbing.ApiStudent.dto.response.MataPelajaranResponse;
import com.dimbing.ApiStudent.service.MataPelajaranService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mata-pelajaran")
@RequiredArgsConstructor
public class MataPelajaranController {

  private final MataPelajaranService mataPelajaranService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ApiResponse<MataPelajaranResponse> craete(@RequestBody MataPelajaranRequest request){
    return ApiResponse.success("Mata pelajaran berhasil dibuat", mataPelajaranService.create(request));
  }

  @PutMapping("/{id}")
  public ApiResponse<MataPelajaranResponse>  update(@PathVariable Long id, @RequestBody MataPelajaranRequest request){
    return ApiResponse.success("Mata pelajaran berhasil diperbarui", mataPelajaranService.update(id, request));
  }

  @GetMapping("/{id}")
  public ApiResponse<MataPelajaranResponse>  getById(@PathVariable Long id){
    return ApiResponse.success(mataPelajaranService.getById(id));
  }

  @GetMapping
  public ApiResponse<List<MataPelajaranResponse>>  getAll(){
    return ApiResponse.success(mataPelajaranService.getAll());
  }

  @GetMapping("/belum-dinilai")
  public ApiResponse<List<MataPelajaranResponse>> getBelumDinilai(){
    return ApiResponse.success(mataPelajaranService.getBelumDinilai());
  }

  @DeleteMapping("/{id}")
  public ApiResponse<Void> deleteById(@PathVariable Long id){
    mataPelajaranService.delete(id);
    return ApiResponse.success("Mata pelajaran berhasil dihapus", null);
  }

}

package com.dimbing.ApiStudent.controller;

import com.dimbing.ApiStudent.dto.request.KelasRequest;
import com.dimbing.ApiStudent.dto.response.ApiResponse;
import com.dimbing.ApiStudent.dto.response.KelasResponse;
import com.dimbing.ApiStudent.service.KelasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kelas")
@RequiredArgsConstructor
public class KelasController {
  private final KelasService kelasService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Secured("ROLE_ADMIN")
  public ApiResponse<KelasResponse> create(@RequestBody KelasRequest kelasRequest){
    return ApiResponse.success("Kelas berhasil dibuat", kelasService.create(kelasRequest));
  }

  @PutMapping("/{id}")
  public ApiResponse<KelasResponse> update(@PathVariable Long id, @RequestBody KelasRequest kelasRequest){
    return ApiResponse.success("Kelas berhasil diperbaharui", kelasService.update(id, kelasRequest));
  }

  @GetMapping("/{id}")
  @Secured({"ROLE_ADMIN", "ROLE_GURU", "ROLE_SISWA"})
  public ApiResponse<KelasResponse> getById(@PathVariable Long id){
    return ApiResponse.success(kelasService.getById(id));
  }

  @GetMapping
  @Secured({"ROLE_ADMIN", "ROLE_GURU", "ROLE_SISWA"})
  public ApiResponse<List<KelasResponse>> getAll(@RequestParam(required = false) String tingkat){
    return ApiResponse.success(kelasService.findAll(tingkat));
  }


  @DeleteMapping("/{id}")
  @Secured({"ROLE_ADMIN", "ROLE_GURU", "ROLE_SISWA"})
  public ApiResponse<Void> deleteById(@PathVariable Long id){
    kelasService.delete(id);
    return ApiResponse.success("Kelas berhasil dihapus", null);
  }



}

package com.dimbing.ApiStudent.service;

import com.dimbing.ApiStudent.dto.request.MataPelajaranRequest;
import com.dimbing.ApiStudent.dto.response.MataPelajaranResponse;

import java.util.List;

public interface MataPelajaranService {

    MataPelajaranResponse create(MataPelajaranRequest request);

    MataPelajaranResponse update(Long id, MataPelajaranRequest request);

    MataPelajaranResponse getById(Long id);

    List<MataPelajaranResponse> getAll();

    List<MataPelajaranResponse> getBelumDinilai();

    void delete(Long id);
}

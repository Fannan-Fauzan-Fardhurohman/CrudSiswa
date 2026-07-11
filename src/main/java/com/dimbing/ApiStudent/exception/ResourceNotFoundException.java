package com.dimbing.ApiStudent.exception;

import jakarta.annotation.Resource;

public class ResourceNotFoundException extends RuntimeException {
  public ResourceNotFoundException(String message) {
    super(message);
  }

  public static ResourceNotFoundException of(String entity, Object id) {
    return new ResourceNotFoundException(entity + " dengan id " + id + " tidak ditemukan");
  }
}


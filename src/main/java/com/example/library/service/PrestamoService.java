package com.example.library.service;

import com.example.library.domain.dto.PrestamoRequest;
import com.example.library.domain.dto.PrestamoResponse;

import java.util.List;

public interface PrestamoService {

    PrestamoResponse registrar(PrestamoRequest request);

    PrestamoResponse devolver(Long prestamoId);

    List<PrestamoResponse> listarPorUsuario(Long usuarioId);

    List<PrestamoResponse> listarPorIsbn(String isbn);
}

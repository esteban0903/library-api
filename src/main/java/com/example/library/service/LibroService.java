package com.example.library.service;

import com.example.library.domain.CrearEjemplarRequest;
import com.example.library.domain.EjemplarResponse;
import com.example.library.domain.LibroRequest;
import com.example.library.domain.LibroResponse;

import java.util.List;

public interface LibroService {

    LibroResponse crear(LibroRequest request);

    List<LibroResponse> listar();

    LibroResponse buscarPorId(Long id);

    LibroResponse actualizar(Long id, LibroRequest request);

    void eliminar(Long id);

    int obtenerEjemplaresDisponibles(String isbn);

    List<EjemplarResponse> listarEjemplaresDisponibles(String isbn);

    List<EjemplarResponse> listarTodosEjemplaresDisponibles();

    List<EjemplarResponse> listarEjemplaresPorLibro(Long libroId);

    EjemplarResponse crearEjemplar(Long libroId, CrearEjemplarRequest request);

    void eliminarEjemplar(Long ejemplarId);
}

package com.example.library.service;

import com.example.library.domain.dto.CrearEjemplarRequest;
import com.example.library.domain.entity.Ejemplar;
import com.example.library.domain.dto.EjemplarResponse;
import com.example.library.domain.enums.EstadoEjemplar;
import com.example.library.domain.entity.Libro;
import com.example.library.domain.dto.LibroRequest;
import com.example.library.domain.dto.LibroResponse;
import com.example.library.exception.BusinessException;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.mapper.LibroMapper;
import com.example.library.repository.EjemplarRepository;
import com.example.library.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;
    private final EjemplarRepository ejemplarRepository;
    private final LibroMapper libroMapper;

    @Override
    @Transactional
    public LibroResponse crear(LibroRequest request) {
        if (libroRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException("El ISBN ya está registrado");
        }
        Libro libro = libroMapper.toEntity(request);
        libro = libroRepository.save(libro);
        return libroMapper.toResponse(libro, 0);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LibroResponse> listar() {
        return libroRepository.findAll()
                .stream()
                .map(libro -> {
                    int disponibles = obtenerEjemplaresDisponibles(libro.getIsbn());
                    return libroMapper.toResponse(libro, disponibles);
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LibroResponse buscarPorId(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id: " + id));
        int disponibles = obtenerEjemplaresDisponibles(libro.getIsbn());
        return libroMapper.toResponse(libro, disponibles);
    }

    @Override
    @Transactional
    public LibroResponse actualizar(Long id, LibroRequest request) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id: " + id));
        if (!libro.getIsbn().equals(request.getIsbn())
                && libroRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException("El ISBN ya está registrado");
        }
        libroMapper.updateEntity(libro, request);
        libro = libroRepository.save(libro);
        int disponibles = obtenerEjemplaresDisponibles(libro.getIsbn());
        return libroMapper.toResponse(libro, disponibles);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new ResourceNotFoundException("Libro no encontrado con id: " + id);
        }
        libroRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public int obtenerEjemplaresDisponibles(String isbn) {
        return (int) ejemplarRepository.countByLibroIsbnAndEstado(isbn, EstadoEjemplar.DISPONIBLE);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EjemplarResponse> listarEjemplaresDisponibles(String isbn) {
        return ejemplarRepository.findByLibroIsbnAndEstado(isbn, EstadoEjemplar.DISPONIBLE)
                .stream()
                .map(this::toEjemplarResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EjemplarResponse> listarTodosEjemplaresDisponibles() {
        return ejemplarRepository.findByEstado(EstadoEjemplar.DISPONIBLE)
                .stream()
                .map(this::toEjemplarResponse)
                .toList();
    }

    private EjemplarResponse toEjemplarResponse(Ejemplar e) {
        return EjemplarResponse.builder()
                .id(e.getId())
                .codigo(e.getCodigo())
                .estado(e.getEstado())
                .isbn(e.getLibro().getIsbn())
                .tituloLibro(e.getLibro().getTitulo())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EjemplarResponse> listarEjemplaresPorLibro(Long libroId) {
        if (!libroRepository.existsById(libroId)) {
            throw new ResourceNotFoundException("Libro no encontrado con id: " + libroId);
        }
        return ejemplarRepository.findByLibroIdOrderByCodigo(libroId)
                .stream()
                .map(this::toEjemplarResponse)
                .toList();
    }

    @Override
    @Transactional
    public EjemplarResponse crearEjemplar(Long libroId, CrearEjemplarRequest request) {
        Libro libro = libroRepository.findById(libroId)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id: " + libroId));
        if (ejemplarRepository.findByLibroIdOrderByCodigo(libroId).stream()
                .anyMatch(e -> e.getCodigo().equals(request.getCodigo()))) {
            throw new BusinessException("Ya existe un ejemplar con el código " + request.getCodigo() + " en este libro");
        }
        Ejemplar ejemplar = Ejemplar.builder()
                .codigo(request.getCodigo())
                .estado(EstadoEjemplar.DISPONIBLE)
                .libro(libro)
                .build();
        ejemplar = ejemplarRepository.save(ejemplar);
        return toEjemplarResponse(ejemplar);
    }

    @Override
    @Transactional
    public void eliminarEjemplar(Long ejemplarId) {
        Ejemplar ejemplar = ejemplarRepository.findById(ejemplarId)
                .orElseThrow(() -> new ResourceNotFoundException("Ejemplar no encontrado con id: " + ejemplarId));
        if (ejemplar.getEstado() == EstadoEjemplar.PRESTADO) {
            throw new BusinessException("No se puede eliminar un ejemplar que está prestado");
        }
        ejemplarRepository.delete(ejemplar);
    }
}

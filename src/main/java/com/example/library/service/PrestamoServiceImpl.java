package com.example.library.service;

import com.example.library.domain.dto.PrestamoRequest;
import com.example.library.domain.dto.PrestamoResponse;
import com.example.library.domain.entity.Ejemplar;
import com.example.library.domain.entity.Prestamo;
import com.example.library.domain.entity.Usuario;
import com.example.library.domain.enums.EstadoEjemplar;
import com.example.library.domain.enums.EstadoPrestamo;
import com.example.library.exception.BusinessException;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.mapper.PrestamoMapper;
import com.example.library.repository.EjemplarRepository;
import com.example.library.repository.PrestamoRepository;
import com.example.library.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EjemplarRepository ejemplarRepository;
    private final PrestamoMapper prestamoMapper;

    @Override
    @Transactional
    public PrestamoResponse registrar(PrestamoRequest request) {
        if (request.getFechaDevolucion().isBefore(request.getFechaPrestamo())) {
            throw new BusinessException("La fecha de devolución debe ser posterior a la fecha de préstamo");
        }

        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + request.getUsuarioId()));

        Ejemplar ejemplar = ejemplarRepository.findById(request.getEjemplarId())
                .orElseThrow(() -> new ResourceNotFoundException("Ejemplar no encontrado con id: " + request.getEjemplarId()));

        if (ejemplar.getEstado() != EstadoEjemplar.DISPONIBLE) {
            throw new BusinessException("El ejemplar no está disponible");
        }

        boolean tienePrestamoActivo = prestamoRepository
                .existsByUsuarioIdAndEjemplarLibroIdAndEstadoPrestamo(
                        usuario.getId(), ejemplar.getLibro().getId(), EstadoPrestamo.ACTIVO);

        if (tienePrestamoActivo) {
            throw new BusinessException("El usuario ya tiene un préstamo activo del mismo libro");
        }

        Prestamo prestamo = Prestamo.builder()
                .fechaPrestamo(request.getFechaPrestamo())
                .fechaDevolucion(request.getFechaDevolucion())
                .estadoPrestamo(EstadoPrestamo.ACTIVO)
                .usuario(usuario)
                .ejemplar(ejemplar)
                .build();

        prestamo = prestamoRepository.save(prestamo);

        ejemplar.setEstado(EstadoEjemplar.PRESTADO);
        ejemplarRepository.save(ejemplar);

        return prestamoMapper.toResponse(prestamo);
    }

    @Override
    @Transactional
    public PrestamoResponse devolver(Long prestamoId) {
        Prestamo prestamo = prestamoRepository.findById(prestamoId)
                .orElseThrow(() -> new ResourceNotFoundException("Préstamo no encontrado con id: " + prestamoId));

        prestamo.setEstadoPrestamo(EstadoPrestamo.DEVUELTO);

        Ejemplar ejemplar = prestamo.getEjemplar();
        ejemplar.setEstado(EstadoEjemplar.DISPONIBLE);

        prestamoRepository.save(prestamo);
        ejemplarRepository.save(ejemplar);

        return prestamoMapper.toResponse(prestamo);
    }

    @Override
    @Transactional
    public List<PrestamoResponse> listarPorUsuario(Long usuarioId) {
        List<Prestamo> prestamos = prestamoRepository.findByUsuarioId(usuarioId);
        prestamos.forEach(this::actualizarVencido);
        return prestamos.stream()
                .map(prestamoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<PrestamoResponse> listarPorIsbn(String isbn) {
        List<Prestamo> prestamos = prestamoRepository.findByEjemplarLibroIsbn(isbn);
        prestamos.forEach(this::actualizarVencido);
        return prestamos.stream()
                .map(prestamoMapper::toResponse)
                .toList();
    }

    private void actualizarVencido(Prestamo prestamo) {
        if (prestamo.getEstadoPrestamo() == EstadoPrestamo.ACTIVO
                && prestamo.getFechaDevolucion() != null
                && prestamo.getFechaDevolucion().isBefore(LocalDate.now())) {
            prestamo.setEstadoPrestamo(EstadoPrestamo.VENCIDO);
            prestamoRepository.save(prestamo);
        }
    }
}

package com.example.library.mapper;

import com.example.library.domain.entity.Prestamo;
import com.example.library.domain.dto.PrestamoResponse;
import org.springframework.stereotype.Component;

@Component
public class PrestamoMapper {

    public PrestamoResponse toResponse(Prestamo prestamo) {
        return PrestamoResponse.builder()
                .id(prestamo.getId())
                .fechaPrestamo(prestamo.getFechaPrestamo())
                .fechaDevolucion(prestamo.getFechaDevolucion())
                .estadoPrestamo(prestamo.getEstadoPrestamo())
                .usuarioId(prestamo.getUsuario().getId())
                .nombreUsuario(prestamo.getUsuario().getNombre() + " " + prestamo.getUsuario().getApellido())
                .ejemplarId(prestamo.getEjemplar().getId())
                .codigoEjemplar(prestamo.getEjemplar().getCodigo())
                .libroId(prestamo.getEjemplar().getLibro().getId())
                .tituloLibro(prestamo.getEjemplar().getLibro().getTitulo())
                .isbn(prestamo.getEjemplar().getLibro().getIsbn())
                .build();
    }
}

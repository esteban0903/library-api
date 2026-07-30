package com.example.library.mapper;

import com.example.library.domain.entity.Libro;
import com.example.library.domain.dto.LibroRequest;
import com.example.library.domain.dto.LibroResponse;
import org.springframework.stereotype.Component;

@Component
public class LibroMapper {

    public Libro toEntity(LibroRequest request) {
        return Libro.builder()
                .titulo(request.getTitulo())
                .isbn(request.getIsbn())
                .autor(request.getAutor())
                .edicion(request.getEdicion())
                .fechaPublicacion(request.getFechaPublicacion())
                .build();
    }

    public LibroResponse toResponse(Libro libro, int ejemplaresDisponibles) {
        return LibroResponse.builder()
                .id(libro.getId())
                .titulo(libro.getTitulo())
                .isbn(libro.getIsbn())
                .autor(libro.getAutor())
                .edicion(libro.getEdicion())
                .fechaPublicacion(libro.getFechaPublicacion())
                .ejemplaresDisponibles(ejemplaresDisponibles)
                .build();
    }

    public void updateEntity(Libro libro, LibroRequest request) {
        libro.setTitulo(request.getTitulo());
        libro.setIsbn(request.getIsbn());
        libro.setAutor(request.getAutor());
        libro.setEdicion(request.getEdicion());
        libro.setFechaPublicacion(request.getFechaPublicacion());
    }
}

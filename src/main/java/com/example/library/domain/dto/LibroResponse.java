package com.example.library.domain.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibroResponse {

    private Long id;
    private String titulo;
    private String isbn;
    private String autor;
    private String edicion;
    private LocalDate fechaPublicacion;
    private int ejemplaresDisponibles;
}

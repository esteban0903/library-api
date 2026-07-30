package com.example.library.domain.dto;

import com.example.library.domain.enums.EstadoPrestamo;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrestamoResponse {

    private Long id;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private EstadoPrestamo estadoPrestamo;

    private Long usuarioId;
    private String nombreUsuario;

    private Long ejemplarId;
    private String codigoEjemplar;

    private Long libroId;
    private String tituloLibro;
    private String isbn;
}

package com.example.library.domain.dto;

import com.example.library.domain.enums.EstadoEjemplar;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EjemplarResponse {

    private Long id;
    private String codigo;
    private EstadoEjemplar estado;
    private String isbn;
    private String tituloLibro;
}

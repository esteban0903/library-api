package com.example.library.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibroRequest {

    @NotBlank
    private String titulo;

    @NotBlank
    private String isbn;

    @NotBlank
    private String autor;

    private String edicion;

    @NotNull
    @PastOrPresent
    private LocalDate fechaPublicacion;
}

package com.example.library.domain.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrestamoRequest {

    @NotNull
    private Long usuarioId;

    @NotNull
    private Long ejemplarId;

    @NotNull
    @PastOrPresent
    private LocalDate fechaPrestamo;

    @NotNull
    private LocalDate fechaDevolucion;
}

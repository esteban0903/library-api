package com.example.library.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearEjemplarRequest {

    @NotBlank
    private String codigo;
}

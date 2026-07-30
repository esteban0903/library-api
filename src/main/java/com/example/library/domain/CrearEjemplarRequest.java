package com.example.library.domain;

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

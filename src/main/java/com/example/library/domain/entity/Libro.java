package com.example.library.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String titulo;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String isbn;

    private String edicion;

    private LocalDate fechaPublicacion;

    @NotBlank
    @Column(nullable = false)
    private String autor;

    @Builder.Default
    @OneToMany(mappedBy = "libro")
    private List<Ejemplar> ejemplares = new ArrayList<>();
}

package com.example.library.repository;

import com.example.library.domain.entity.Ejemplar;
import com.example.library.domain.enums.EstadoEjemplar;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {

    List<Ejemplar> findByLibroIsbnAndEstado(String isbn, EstadoEjemplar estado);

    Optional<Ejemplar> findByIdAndEstado(Long id, EstadoEjemplar estado);

    long countByLibroIsbnAndEstado(String isbn, EstadoEjemplar estado);

    List<Ejemplar> findByEstado(EstadoEjemplar estado);

    List<Ejemplar> findByLibroIdOrderByCodigo(Long libroId);
}

package com.example.library.repository;

import com.example.library.domain.enums.EstadoPrestamo;
import com.example.library.domain.entity.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioId(Long usuarioId);

    List<Prestamo> findByEjemplarLibroIsbn(String isbn);

    List<Prestamo> findByUsuarioIdAndEstadoPrestamo(Long usuarioId, EstadoPrestamo estadoPrestamo);

    boolean existsByUsuarioIdAndEjemplarLibroIdAndEstadoPrestamo(Long usuarioId, Long libroId, EstadoPrestamo estadoPrestamo);

    Optional<Prestamo> findByEjemplarIdAndEstadoPrestamo(Long ejemplarId, EstadoPrestamo estadoPrestamo);
}

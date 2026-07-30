package com.example.library.controller;

import com.example.library.domain.dto.CrearEjemplarRequest;
import com.example.library.domain.dto.EjemplarResponse;
import com.example.library.domain.dto.LibroRequest;
import com.example.library.domain.dto.LibroResponse;
import com.example.library.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
@RequiredArgsConstructor
@Tag(name = "Libros", description = "Gestión de libros")
public class LibroController {

    private final LibroService libroService;

    @PostMapping
    @Operation(summary = "Crear libro", description = "Registra un nuevo libro en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Libro creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o ISBN duplicado", content = @Content)
    })
    public ResponseEntity<LibroResponse> crear(@Valid @RequestBody LibroRequest request) {
        LibroResponse response = libroService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Listar libros", description = "Obtiene todos los libros registrados con ejemplares disponibles")
    @ApiResponse(responseCode = "200", description = "Lista de libros")
    public ResponseEntity<List<LibroResponse>> listar() {
        return ResponseEntity.ok(libroService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar libro por ID", description = "Obtiene un libro por su identificador único")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro encontrado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<LibroResponse> buscarPorId(
            @Parameter(description = "ID del libro") @PathVariable Long id) {
        return ResponseEntity.ok(libroService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar libro", description = "Actualiza los datos de un libro existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o ISBN duplicado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<LibroResponse> actualizar(
            @Parameter(description = "ID del libro") @PathVariable Long id,
            @Valid @RequestBody LibroRequest request) {
        return ResponseEntity.ok(libroService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar libro", description = "Elimina un libro del sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Libro eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content),
            @ApiResponse(responseCode = "409", description = "No se puede eliminar porque tiene registros asociados", content = @Content)
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del libro") @PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/isbn/{isbn}/disponibles")
    @Operation(summary = "Obtener ejemplares disponibles", description = "Obtiene la cantidad de ejemplares disponibles de un libro por su ISBN")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cantidad de ejemplares disponibles"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<Integer> obtenerDisponibles(
            @Parameter(description = "ISBN del libro") @PathVariable String isbn) {
        return ResponseEntity.ok(libroService.obtenerEjemplaresDisponibles(isbn));
    }

    @GetMapping("/isbn/{isbn}/ejemplares")
    @Operation(summary = "Listar ejemplares disponibles", description = "Obtiene los ejemplares disponibles de un libro por su ISBN")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de ejemplares disponibles"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<List<EjemplarResponse>> listarEjemplaresDisponibles(
            @Parameter(description = "ISBN del libro") @PathVariable String isbn) {
        return ResponseEntity.ok(libroService.listarEjemplaresDisponibles(isbn));
    }

    @GetMapping("/ejemplares/disponibles")
    @Operation(summary = "Listar todos los ejemplares disponibles", description = "Obtiene todos los ejemplares disponibles en el sistema con información del libro")
    @ApiResponse(responseCode = "200", description = "Lista de ejemplares disponibles")
    public ResponseEntity<List<EjemplarResponse>> listarTodosEjemplaresDisponibles() {
        return ResponseEntity.ok(libroService.listarTodosEjemplaresDisponibles());
    }

    @GetMapping("/{id}/ejemplares")
    @Operation(summary = "Listar ejemplares de un libro", description = "Obtiene todos los ejemplares de un libro por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de ejemplares"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<List<EjemplarResponse>> listarEjemplaresPorLibro(
            @Parameter(description = "ID del libro") @PathVariable Long id) {
        return ResponseEntity.ok(libroService.listarEjemplaresPorLibro(id));
    }

    @PostMapping("/{id}/ejemplares")
    @Operation(summary = "Crear ejemplar", description = "Agrega un nuevo ejemplar disponible a un libro")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Ejemplar creado"),
            @ApiResponse(responseCode = "400", description = "Código inválido o duplicado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<EjemplarResponse> crearEjemplar(
            @Parameter(description = "ID del libro") @PathVariable Long id,
            @Valid @RequestBody CrearEjemplarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(libroService.crearEjemplar(id, request));
    }

    @DeleteMapping("/ejemplares/{ejemplarId}")
    @Operation(summary = "Eliminar ejemplar", description = "Elimina un ejemplar del sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Ejemplar eliminado"),
            @ApiResponse(responseCode = "400", description = "No se puede eliminar un ejemplar prestado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Ejemplar no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminarEjemplar(
            @Parameter(description = "ID del ejemplar") @PathVariable Long ejemplarId) {
        libroService.eliminarEjemplar(ejemplarId);
        return ResponseEntity.noContent().build();
    }
}

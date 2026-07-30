package com.example.library.controller;

import com.example.library.domain.dto.PrestamoRequest;
import com.example.library.domain.dto.PrestamoResponse;
import com.example.library.service.PrestamoService;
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
@RequestMapping("/prestamos")
@RequiredArgsConstructor
@Tag(name = "Préstamos", description = "Gestión de préstamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    @PostMapping
    @Operation(summary = "Registrar préstamo", description = "Registra un nuevo préstamo de un ejemplar a un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Préstamo registrado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos, ejemplar no disponible o usuario ya tiene préstamo activo del mismo libro", content = @Content),
            @ApiResponse(responseCode = "404", description = "Usuario o ejemplar no encontrado", content = @Content)
    })
    public ResponseEntity<PrestamoResponse> registrar(@Valid @RequestBody PrestamoRequest request) {
        PrestamoResponse response = prestamoService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}/devolver")
    @Operation(summary = "Devolver préstamo", description = "Registra la devolución de un préstamo activo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamo devuelto exitosamente"),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado", content = @Content)
    })
    public ResponseEntity<PrestamoResponse> devolver(
            @Parameter(description = "ID del préstamo") @PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.devolver(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Listar préstamos por usuario", description = "Obtiene todos los préstamos de un usuario")
    @ApiResponse(responseCode = "200", description = "Lista de préstamos del usuario")
    public ResponseEntity<List<PrestamoResponse>> listarPorUsuario(
            @Parameter(description = "ID del usuario") @PathVariable Long usuarioId) {
        return ResponseEntity.ok(prestamoService.listarPorUsuario(usuarioId));
    }

    @GetMapping("/libro/{isbn}")
    @Operation(summary = "Listar préstamos por ISBN", description = "Obtiene todos los préstamos de un libro por su ISBN")
    @ApiResponse(responseCode = "200", description = "Lista de préstamos del libro")
    public ResponseEntity<List<PrestamoResponse>> listarPorLibro(
            @Parameter(description = "ISBN del libro") @PathVariable String isbn) {
        return ResponseEntity.ok(prestamoService.listarPorIsbn(isbn));
    }
}

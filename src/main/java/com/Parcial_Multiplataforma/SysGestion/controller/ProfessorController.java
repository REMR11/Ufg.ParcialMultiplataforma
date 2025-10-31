package com.Parcial_Multiplataforma.SysGestion.controller;

import com.Parcial_Multiplataforma.SysGestion.dto.ProfessorDTO;
import com.Parcial_Multiplataforma.SysGestion.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
@Tag(name = "Profesores", description = "API para gestión de profesores")
@SecurityRequirement(name = "bearerAuth")
public class ProfessorController {

    private final ProfessorService professorService;

    @Operation(summary = "Obtener todos los profesores", description = "Retorna una lista de todos los profesores registrados")
    @ApiResponse(responseCode = "200", description = "Lista de profesores obtenida exitosamente")
    @GetMapping
    public ResponseEntity<List<ProfessorDTO>> getAllProfessors() {
        return ResponseEntity.ok(professorService.findAll());
    }

    @Operation(summary = "Obtener profesor por ID", description = "Retorna un profesor específico por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profesor encontrado"),
            @ApiResponse(responseCode = "404", description = "Profesor no encontrado", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProfessorDTO> getProfessor(
            @Parameter(description = "ID del profesor", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(professorService.findById(id));
    }

    @Operation(summary = "Crear nuevo profesor", description = "Crea un nuevo profesor en el sistema. Requiere rol ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Profesor creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content)
    })
    @PostMapping
    public ResponseEntity<ProfessorDTO> createProfessor(@Valid @RequestBody ProfessorDTO professorDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(professorService.create(professorDTO));
    }

    @Operation(summary = "Actualizar profesor", description = "Actualiza la información de un profesor existente. Requiere rol ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profesor actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Profesor no encontrado", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProfessorDTO> updateProfessor(
            @Parameter(description = "ID del profesor", required = true) @PathVariable Long id,
            @Valid @RequestBody ProfessorDTO professorDTO) {
        return ResponseEntity.ok(professorService.update(id, professorDTO));
    }

    @Operation(summary = "Eliminar profesor", description = "Elimina un profesor del sistema. Requiere rol ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Profesor eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Profesor no encontrado", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfessor(
            @Parameter(description = "ID del profesor", required = true) @PathVariable Long id) {
        professorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


package com.Parcial_Multiplataforma.SysGestion.controller;

import com.Parcial_Multiplataforma.SysGestion.dto.GradeDTO;
import com.Parcial_Multiplataforma.SysGestion.service.GradeService;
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
@RequestMapping("/api/grades")
@RequiredArgsConstructor
@Tag(name = "Calificaciones", description = "API para gestión de calificaciones de estudiantes. Requiere rol PROFESSOR o ADMIN")
@SecurityRequirement(name = "bearerAuth")
public class GradeController {

    private final GradeService gradeService;

    @Operation(summary = "Obtener todas las calificaciones", description = "Retorna una lista de todas las calificaciones")
    @ApiResponse(responseCode = "200", description = "Lista de calificaciones obtenida exitosamente")
    @GetMapping
    public ResponseEntity<List<GradeDTO>> getAllGrades() {
        return ResponseEntity.ok(gradeService.findAll());
    }

    @Operation(summary = "Obtener calificación por ID", description = "Retorna una calificación específica por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Calificación encontrada"),
            @ApiResponse(responseCode = "404", description = "Calificación no encontrada", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<GradeDTO> getGrade(
            @Parameter(description = "ID de la calificación", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(gradeService.findById(id));
    }

    @Operation(summary = "Obtener calificaciones por matrícula", description = "Retorna las calificaciones de una matrícula específica")
    @ApiResponse(responseCode = "200", description = "Lista de calificaciones de la matrícula")
    @GetMapping("/enrollment/{enrollmentId}")
    public ResponseEntity<List<GradeDTO>> getGradesByEnrollment(
            @Parameter(description = "ID de la matrícula", required = true) @PathVariable Long enrollmentId) {
        return ResponseEntity.ok(gradeService.findByEnrollmentId(enrollmentId));
    }

    @Operation(summary = "Crear nueva calificación", description = "Asigna una calificación a una matrícula. Requiere rol PROFESSOR o ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Calificación creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o calificación ya existe", content = @Content)
    })
    @PostMapping
    public ResponseEntity<GradeDTO> createGrade(@Valid @RequestBody GradeDTO gradeDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gradeService.create(gradeDTO));
    }

    @Operation(summary = "Actualizar calificación", description = "Actualiza una calificación existente. Requiere rol PROFESSOR o ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Calificación actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Calificación no encontrada", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<GradeDTO> updateGrade(
            @Parameter(description = "ID de la calificación", required = true) @PathVariable Long id,
            @Valid @RequestBody GradeDTO gradeDTO) {
        return ResponseEntity.ok(gradeService.update(id, gradeDTO));
    }

    @Operation(summary = "Eliminar calificación", description = "Elimina una calificación del sistema. Requiere rol PROFESSOR o ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Calificación eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Calificación no encontrada", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(
            @Parameter(description = "ID de la calificación", required = true) @PathVariable Long id) {
        gradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


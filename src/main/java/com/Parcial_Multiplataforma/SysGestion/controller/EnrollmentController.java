package com.Parcial_Multiplataforma.SysGestion.controller;

import com.Parcial_Multiplataforma.SysGestion.dto.EnrollmentDTO;
import com.Parcial_Multiplataforma.SysGestion.service.EnrollmentService;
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
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@Tag(name = "Matrículas", description = "API para gestión de matrículas de estudiantes en cursos")
@SecurityRequirement(name = "bearerAuth")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Operation(summary = "Obtener todas las matrículas", description = "Retorna una lista de todas las matrículas")
    @ApiResponse(responseCode = "200", description = "Lista de matrículas obtenida exitosamente")
    @GetMapping
    public ResponseEntity<List<EnrollmentDTO>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.findAll());
    }

    @Operation(summary = "Obtener matrícula por ID", description = "Retorna una matrícula específica por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Matrícula encontrada"),
            @ApiResponse(responseCode = "404", description = "Matrícula no encontrada", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> getEnrollment(
            @Parameter(description = "ID de la matrícula", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.findById(id));
    }

    @Operation(summary = "Obtener matrículas por estudiante", description = "Retorna todas las matrículas de un estudiante específico")
    @ApiResponse(responseCode = "200", description = "Lista de matrículas del estudiante")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<EnrollmentDTO>> getEnrollmentsByStudent(
            @Parameter(description = "ID del estudiante", required = true) @PathVariable Long studentId) {
        return ResponseEntity.ok(enrollmentService.findByStudentId(studentId));
    }

    @Operation(summary = "Obtener matrículas por curso", description = "Retorna todas las matrículas de un curso específico")
    @ApiResponse(responseCode = "200", description = "Lista de matrículas del curso")
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<EnrollmentDTO>> getEnrollmentsByCourse(
            @Parameter(description = "ID del curso", required = true) @PathVariable Long courseId) {
        return ResponseEntity.ok(enrollmentService.findByCourseId(courseId));
    }

    @Operation(summary = "Crear nueva matrícula", description = "Registra un estudiante en un curso. Requiere rol STUDENT o ADMIN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Matrícula creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o estudiante ya matriculado", content = @Content)
    })
    @PostMapping
    public ResponseEntity<EnrollmentDTO> createEnrollment(@Valid @RequestBody EnrollmentDTO enrollmentDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.create(enrollmentDTO));
    }

    @Operation(summary = "Eliminar matrícula", description = "Elimina una matrícula del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Matrícula eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Matrícula no encontrada", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(
            @Parameter(description = "ID de la matrícula", required = true) @PathVariable Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


package com.Parcial_Multiplataforma.SysGestion.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EnrollmentDTO {
    private Long id;
    
    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long studentId;
    
    private String studentName;
    
    @NotNull(message = "El ID del curso es obligatorio")
    private Long courseId;
    
    private String courseName;
    
    @NotNull(message = "La fecha de matrícula es obligatoria")
    private LocalDate enrollmentDate;
}


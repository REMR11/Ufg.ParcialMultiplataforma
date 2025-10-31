package com.Parcial_Multiplataforma.SysGestion.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GradeDTO {
    private Long id;
    
    @NotNull(message = "El ID de la matrícula es obligatorio")
    private Long enrollmentId;
    
    private String studentName;
    private String courseName;
    
    @NotNull(message = "La calificación es obligatoria")
    @Min(value = 0, message = "La calificación debe ser mayor o igual a 0")
    @Max(value = 100, message = "La calificación debe ser menor o igual a 100")
    private Integer grade;
}


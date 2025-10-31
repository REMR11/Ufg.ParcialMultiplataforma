package com.Parcial_Multiplataforma.SysGestion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CourseDTO {
    private Long id;
    
    @NotBlank(message = "El nombre del curso es obligatorio")
    private String name;
    
    private Long professorId;
    private String professorName;
}


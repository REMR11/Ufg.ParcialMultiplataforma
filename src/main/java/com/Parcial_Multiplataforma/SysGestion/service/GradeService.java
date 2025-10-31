package com.Parcial_Multiplataforma.SysGestion.service;

import com.Parcial_Multiplataforma.SysGestion.dto.GradeDTO;
import com.Parcial_Multiplataforma.SysGestion.model.Enrollment;
import com.Parcial_Multiplataforma.SysGestion.model.Grade;
import com.Parcial_Multiplataforma.SysGestion.repository.EnrollmentRepository;
import com.Parcial_Multiplataforma.SysGestion.repository.GradeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeService {

    private final GradeRepository gradeRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Transactional(readOnly = true)
    public List<GradeDTO> findAll() {
        return gradeRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GradeDTO findById(Long id) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificación no encontrada con ID: " + id));
        return toDTO(grade);
    }

    @Transactional(readOnly = true)
    public List<GradeDTO> findByEnrollmentId(Long enrollmentId) {
        return gradeRepository.findAll().stream()
                .filter(g -> g.getEnrollment().getId().equals(enrollmentId))
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public GradeDTO create(GradeDTO dto) {
        Enrollment enrollment = enrollmentRepository.findById(dto.getEnrollmentId())
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada con ID: " + dto.getEnrollmentId()));

        // Verificar si ya existe una calificación para esta matrícula
        gradeRepository.findAll().stream()
                .filter(g -> g.getEnrollment().getId().equals(dto.getEnrollmentId()))
                .findFirst()
                .ifPresent(g -> {
                    throw new RuntimeException("Ya existe una calificación para esta matrícula");
                });

        Grade grade = new Grade();
        grade.setEnrollment(enrollment);
        grade.setGrade(dto.getGrade());

        grade = gradeRepository.save(grade);
        return toDTO(grade);
    }

    @Transactional
    public GradeDTO update(Long id, GradeDTO dto) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificación no encontrada con ID: " + id));

        grade.setGrade(dto.getGrade());

        grade = gradeRepository.save(grade);
        return toDTO(grade);
    }

    @Transactional
    public void delete(Long id) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificación no encontrada con ID: " + id));
        gradeRepository.delete(grade);
    }

    private GradeDTO toDTO(Grade grade) {
        GradeDTO dto = new GradeDTO();
        dto.setId(grade.getId());
        dto.setEnrollmentId(grade.getEnrollment().getId());
        dto.setStudentName(grade.getEnrollment().getStudent().getFirstName() + " " +
                          grade.getEnrollment().getStudent().getLastName());
        dto.setCourseName(grade.getEnrollment().getCourse().getName());
        dto.setGrade(grade.getGrade());
        return dto;
    }
}


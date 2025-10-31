package com.Parcial_Multiplataforma.SysGestion.service;



import com.Parcial_Multiplataforma.SysGestion.dto.EnrollmentDTO;
import com.Parcial_Multiplataforma.SysGestion.model.Course;
import com.Parcial_Multiplataforma.SysGestion.model.Enrollment;
import com.Parcial_Multiplataforma.SysGestion.model.Student;
import com.Parcial_Multiplataforma.SysGestion.repository.CourseRepository;
import com.Parcial_Multiplataforma.SysGestion.repository.EnrollmentRepository;
import com.Parcial_Multiplataforma.SysGestion.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public List<EnrollmentDTO> findAll() {
        return enrollmentRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EnrollmentDTO findById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada con ID: " + id));
        return toDTO(enrollment);
    }

    @Transactional(readOnly = true)
    public List<EnrollmentDTO> findByStudentId(Long studentId) {
        return enrollmentRepository.findAll().stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EnrollmentDTO> findByCourseId(Long courseId) {
        return enrollmentRepository.findAll().stream()
                .filter(e -> e.getCourse().getId().equals(courseId))
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public EnrollmentDTO create(EnrollmentDTO dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + dto.getStudentId()));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + dto.getCourseId()));

        // Verificar si ya existe la matrícula
        enrollmentRepository.findAll().stream()
                .filter(e -> e.getStudent().getId().equals(dto.getStudentId()) &&
                            e.getCourse().getId().equals(dto.getCourseId()))
                .findFirst()
                .ifPresent(e -> {
                    throw new RuntimeException("El estudiante ya está matriculado en este curso");
                });

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(dto.getEnrollmentDate() != null ? dto.getEnrollmentDate() : LocalDate.now());

        enrollment = enrollmentRepository.save(enrollment);
        return toDTO(enrollment);
    }

    @Transactional
    public void delete(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada con ID: " + id));
        enrollmentRepository.delete(enrollment);
    }

    private EnrollmentDTO toDTO(Enrollment enrollment) {
        EnrollmentDTO dto = new EnrollmentDTO();
        dto.setId(enrollment.getId());
        dto.setStudentId(enrollment.getStudent().getId());
        dto.setStudentName(enrollment.getStudent().getFirstName() + " " + enrollment.getStudent().getLastName());
        dto.setCourseId(enrollment.getCourse().getId());
        dto.setCourseName(enrollment.getCourse().getName());
        dto.setEnrollmentDate(enrollment.getEnrollmentDate());
        return dto;
    }
}


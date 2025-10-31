package com.Parcial_Multiplataforma.SysGestion.service;


import com.Parcial_Multiplataforma.SysGestion.dto.CourseDTO;
import com.Parcial_Multiplataforma.SysGestion.model.Course;
import com.Parcial_Multiplataforma.SysGestion.model.Professor;
import com.Parcial_Multiplataforma.SysGestion.repository.CourseRepository;
import com.Parcial_Multiplataforma.SysGestion.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final ProfessorRepository professorRepository;

    @Transactional(readOnly = true)
    public List<CourseDTO> findAll() {
        return courseRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CourseDTO findById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
        return toDTO(course);
    }

    @Transactional
    public CourseDTO create(CourseDTO dto) {
        Course course = new Course();
        course.setName(dto.getName());

        if (dto.getProfessorId() != null) {
            Professor professor = professorRepository.findById(dto.getProfessorId())
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + dto.getProfessorId()));
            course.setProfessor(professor);
        }

        course = courseRepository.save(course);
        return toDTO(course);
    }

    @Transactional
    public CourseDTO update(Long id, CourseDTO dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));

        course.setName(dto.getName());

        if (dto.getProfessorId() != null) {
            Professor professor = professorRepository.findById(dto.getProfessorId())
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + dto.getProfessorId()));
            course.setProfessor(professor);
        } else {
            course.setProfessor(null);
        }

        course = courseRepository.save(course);
        return toDTO(course);
    }

    @Transactional
    public void delete(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
        courseRepository.delete(course);
    }

    private CourseDTO toDTO(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setName(course.getName());
        if (course.getProfessor() != null) {
            dto.setProfessorId(course.getProfessor().getId());
            dto.setProfessorName(course.getProfessor().getFirstName() + " " + course.getProfessor().getLastName());
        }
        return dto;
    }
}


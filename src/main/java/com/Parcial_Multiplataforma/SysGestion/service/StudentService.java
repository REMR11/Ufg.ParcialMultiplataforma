package com.Parcial_Multiplataforma.SysGestion.service;


import com.Parcial_Multiplataforma.SysGestion.dto.StudentDTO;
import com.Parcial_Multiplataforma.SysGestion.model.Role;
import com.Parcial_Multiplataforma.SysGestion.model.Student;
import com.Parcial_Multiplataforma.SysGestion.model.User;
import com.Parcial_Multiplataforma.SysGestion.repository.StudentRepository;
import com.Parcial_Multiplataforma.SysGestion.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<StudentDTO> findAll() {
        return studentRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public StudentDTO findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        return toDTO(student);
    }

    @Transactional
    public StudentDTO create(StudentDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());

        // Crear usuario asociado
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode("password123")); // Password por defecto
        user.setRole(Role.STUDENT);
        user = userRepository.save(user);

        student.setUser(user);
        student = studentRepository.save(student);
        return toDTO(student);
    }

    @Transactional
    public StudentDTO update(Long id, StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());

        if (dto.getEmail() != null && student.getUser() != null) {
            student.getUser().setEmail(dto.getEmail());
            userRepository.save(student.getUser());
        }

        student = studentRepository.save(student);
        return toDTO(student);
    }

    @Transactional
    public void delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        studentRepository.delete(student);
    }

    private StudentDTO toDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setFullName(student.getFirstName() + " " + student.getLastName());
        if (student.getUser() != null) {
            dto.setEmail(student.getUser().getEmail());
        }
        return dto;
    }
}


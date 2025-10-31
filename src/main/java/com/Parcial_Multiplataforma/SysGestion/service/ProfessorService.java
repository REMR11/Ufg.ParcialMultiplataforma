package com.Parcial_Multiplataforma.SysGestion.service;

import com.Parcial_Multiplataforma.SysGestion.dto.ProfessorDTO;
import com.Parcial_Multiplataforma.SysGestion.model.Professor;
import com.Parcial_Multiplataforma.SysGestion.model.Role;
import com.Parcial_Multiplataforma.SysGestion.model.User;
import com.Parcial_Multiplataforma.SysGestion.repository.ProfessorRepository;
import com.Parcial_Multiplataforma.SysGestion.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<ProfessorDTO> findAll() {
        return professorRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProfessorDTO findById(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
        return toDTO(professor);
    }

    @Transactional
    public ProfessorDTO create(ProfessorDTO dto) {
        Professor professor = new Professor();
        professor.setFirstName(dto.getFirstName());
        professor.setLastName(dto.getLastName());

        // Crear usuario asociado
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode("password123")); // Password por defecto
        user.setRole(Role.PROFESSOR);
        user = userRepository.save(user);

        professor.setUser(user);
        professor = professorRepository.save(professor);
        return toDTO(professor);
    }

    @Transactional
    public ProfessorDTO update(Long id, ProfessorDTO dto) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));

        professor.setFirstName(dto.getFirstName());
        professor.setLastName(dto.getLastName());

        if (dto.getEmail() != null && professor.getUser() != null) {
            professor.getUser().setEmail(dto.getEmail());
            userRepository.save(professor.getUser());
        }

        professor = professorRepository.save(professor);
        return toDTO(professor);
    }

    @Transactional
    public void delete(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
        professorRepository.delete(professor);
    }

    private ProfessorDTO toDTO(Professor professor) {
        ProfessorDTO dto = new ProfessorDTO();
        dto.setId(professor.getId());
        dto.setFirstName(professor.getFirstName());
        dto.setLastName(professor.getLastName());
        if (professor.getUser() != null) {
            dto.setEmail(professor.getUser().getEmail());
        }
        return dto;
    }
}


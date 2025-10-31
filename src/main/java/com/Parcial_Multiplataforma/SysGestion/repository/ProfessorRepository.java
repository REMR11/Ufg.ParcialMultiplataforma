package com.Parcial_Multiplataforma.SysGestion.repository;


import com.Parcial_Multiplataforma.SysGestion.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}

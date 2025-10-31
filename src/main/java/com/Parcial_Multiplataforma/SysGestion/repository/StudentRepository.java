package com.Parcial_Multiplataforma.SysGestion.repository;

import com.Parcial_Multiplataforma.SysGestion.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}

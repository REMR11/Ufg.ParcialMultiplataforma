package com.Parcial_Multiplataforma.SysGestion.repository;

import com.Parcial_Multiplataforma.SysGestion.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
}

package com.Parcial_Multiplataforma.SysGestion.repository;


import com.Parcial_Multiplataforma.SysGestion.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}

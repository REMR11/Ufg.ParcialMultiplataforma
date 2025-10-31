package com.Parcial_Multiplataforma.SysGestion.repository;


import com.Parcial_Multiplataforma.SysGestion.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}

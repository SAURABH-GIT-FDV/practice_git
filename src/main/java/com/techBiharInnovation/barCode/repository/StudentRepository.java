package com.techBiharInnovation.barCode.repository;

import com.techBiharInnovation.barCode.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

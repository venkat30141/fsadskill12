package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.springmvc.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
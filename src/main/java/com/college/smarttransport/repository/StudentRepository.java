package com.college.smarttransport.repository;

import com.college.smarttransport.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
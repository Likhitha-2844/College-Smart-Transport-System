package com.college.smarttransport.repository;

import com.college.smarttransport.entity.BusPass;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BusPassRepository extends JpaRepository<BusPass, Long> {

    List<BusPass> findByStudentId(String studentId);

}
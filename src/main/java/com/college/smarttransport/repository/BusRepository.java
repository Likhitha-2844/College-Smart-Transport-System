package com.college.smarttransport.repository;

import com.college.smarttransport.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Long> {
}
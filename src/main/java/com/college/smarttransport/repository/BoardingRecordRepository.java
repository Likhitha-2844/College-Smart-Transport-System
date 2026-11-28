package com.college.smarttransport.repository;

import com.college.smarttransport.entity.BoardingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface BoardingRecordRepository
        extends JpaRepository<BoardingRecord, Long> {

    boolean existsByPassNumberAndBoardingTimeBetween(
            String passNumber,
            LocalDateTime startTime,
            LocalDateTime endTime);

    long countByBoardingTimeBetween(
            LocalDateTime startTime,
            LocalDateTime endTime);

    long countDistinctStudentIdByBoardingTimeBetween(
            LocalDateTime startTime,
            LocalDateTime endTime);

    @Query("SELECT b.busNumber, COUNT(b) FROM BoardingRecord b GROUP BY b.busNumber")
    List<Object[]> getBusWiseBoardingCount();

    List<BoardingRecord> findByBoardingTimeBetween(
            LocalDateTime startTime,
            LocalDateTime endTime);
}
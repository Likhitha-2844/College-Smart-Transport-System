
package com.college.smarttransport.controller;

import com.college.smarttransport.entity.BoardingRecord;
import com.college.smarttransport.entity.BusPass;
import com.college.smarttransport.repository.BoardingRecordRepository;
import com.college.smarttransport.repository.BusPassRepository;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api/boarding")
@CrossOrigin(origins = "*")
public class BoardingController {

    private final BusPassRepository busPassRepository;
    private final BoardingRecordRepository boardingRecordRepository;

    public BoardingController(
            BusPassRepository busPassRepository,
            BoardingRecordRepository boardingRecordRepository) {

        this.busPassRepository = busPassRepository;
        this.boardingRecordRepository = boardingRecordRepository;
    }

    // Verify bus pass and record boarding
    @GetMapping("/verify/{passNumber}")
    public String verifyBoarding(@PathVariable String passNumber) {

        List<BusPass> passes = busPassRepository.findAll();

        for (BusPass pass : passes) {

            if (passNumber.equals(pass.getPassNumber())) {

                if (!"PAID".equalsIgnoreCase(pass.getPaymentStatus())) {
                    return "BOARDING DENIED: Payment is not completed.";
                }

                if (!"ACTIVE".equalsIgnoreCase(pass.getPassStatus())) {
                    return "BOARDING DENIED: Bus pass is not active.";
                }

                String today = LocalDate.now().toString();

                if (pass.getValidFrom() != null
                        && !pass.getValidFrom().isBlank()
                        && today.compareTo(pass.getValidFrom()) < 0) {
                    return "BOARDING DENIED: Bus pass is not valid yet.";
                }

                if (pass.getValidUntil() != null
                        && !pass.getValidUntil().isBlank()
                        && today.compareTo(pass.getValidUntil()) > 0) {
                    return "BOARDING DENIED: Bus pass has expired.";
                }

                // Prevent duplicate boarding on the same day
                LocalDate currentDate = LocalDate.now();

                LocalDateTime startOfDay = currentDate.atStartOfDay();
                LocalDateTime endOfDay = currentDate.atTime(LocalTime.MAX);

                boolean alreadyBoarded =
                        boardingRecordRepository
                                .existsByPassNumberAndBoardingTimeBetween(
                                        pass.getPassNumber(),
                                        startOfDay,
                                        endOfDay);

                if (alreadyBoarded) {
                    return "BOARDING DENIED: Already boarded today.";
                }

                // Save boarding record
                BoardingRecord record = new BoardingRecord();

                record.setStudentId(pass.getStudentId());
                record.setStudentName(pass.getStudentName());
                record.setPassNumber(pass.getPassNumber());
                record.setBusNumber(pass.getBusNumber());
                record.setRouteName(pass.getRouteName());
                record.setBoardingTime(LocalDateTime.now());

                boardingRecordRepository.save(record);

                return "BOARDING APPROVED: "
                        + pass.getStudentName()
                        + " | Pass: " + pass.getPassNumber()
                        + " | Bus: " + pass.getBusNumber()
                        + " | Route: " + pass.getRouteName()
                        + " | Boarding recorded successfully.";
            }
        }

        return "BOARDING DENIED: Bus pass not found.";
    }

    // View all boarding history
    @GetMapping("/history")
    public List<BoardingRecord> getBoardingHistory() {
        return boardingRecordRepository.findAll();
    }

    // Today's boarding statistics
    @GetMapping("/stats")
    public Map<String, Object> getBoardingStats() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        long totalBoardings =
                boardingRecordRepository.countByBoardingTimeBetween(
                        startOfDay, endOfDay);

        long uniqueStudents =
                boardingRecordRepository
                        .countDistinctStudentIdByBoardingTimeBetween(
                                startOfDay, endOfDay);

        return Map.of(
                "date", today.toString(),
                "totalBoardings", totalBoardings,
                "uniqueStudents", uniqueStudents
        );
    }

    // Bus-wise boarding report
    @GetMapping("/bus-wise")
    public List<Map<String, Object>> getBusWiseBoardingReport() {

        List<Object[]> results =
                boardingRecordRepository.getBusWiseBoardingCount();

        return results.stream()
                .map(result -> Map.of(
                        "busNumber", result[0],
                        "totalBoardings", result[1]))
                .collect(Collectors.toList());
    }

    // Date-wise boarding report
    @GetMapping("/date-wise")
    public List<BoardingRecord> getBoardingsByDate(
            @RequestParam String date) {

        LocalDate selectedDate = LocalDate.parse(date);

        LocalDateTime startOfDay = selectedDate.atStartOfDay();
        LocalDateTime endOfDay = selectedDate.atTime(LocalTime.MAX);

        return boardingRecordRepository.findByBoardingTimeBetween(
                startOfDay, endOfDay);
    }

    // Weekly boarding trend (last 7 days including today)
    @GetMapping("/weekly")
    public List<Map<String, Object>> getWeeklyBoardingTrend() {

        List<Map<String, Object>> weeklyData = new ArrayList<>();

        LocalDate today = LocalDate.now();

        // Start from 6 days ago to include 7 days total
        for (int i = 6; i >= 0; i--) {

            LocalDate date = today.minusDays(i);

            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

            List<BoardingRecord> records =
                    boardingRecordRepository.findByBoardingTimeBetween(
                            startOfDay, endOfDay);

            Map<String, Object> dayData = new LinkedHashMap<>();

            dayData.put("day", date.getDayOfWeek().toString());
            dayData.put("totalBoardings", records.size());
            dayData.put("date", date.toString());

            weeklyData.add(dayData);
        }

        return weeklyData;
    }
    // Monthly Boarding Trend
@GetMapping("/monthly")
public List<Map<String, Object>> getMonthlyBoardingTrend(
        @RequestParam(required = false) String month) {

    YearMonth selectedMonth = (month == null || month.isEmpty())
            ? YearMonth.now()
            : YearMonth.parse(month);

    List<Map<String, Object>> monthlyData = new ArrayList<>();

    for (int day = 1; day <= selectedMonth.lengthOfMonth(); day++) {

        LocalDate date = selectedMonth.atDay(day);

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

        List<BoardingRecord> records =
                boardingRecordRepository.findByBoardingTimeBetween(
                        startOfDay, endOfDay);

        Map<String, Object> dayData = new LinkedHashMap<>();

        dayData.put("day", day);
        dayData.put("date", date.toString());
        dayData.put("totalBoardings", records.size());

        monthlyData.add(dayData);
    }
    return monthlyData;
}
}

package com.college.smarttransport.service;

import com.college.smarttransport.entity.Bus;
import com.college.smarttransport.repository.BusRepository;
import com.college.smarttransport.repository.BoardingRecordRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BusService {

    private final BusRepository busRepository;
    private final BoardingRecordRepository boardingRecordRepository;

    public BusService(BusRepository busRepository,
                      BoardingRecordRepository boardingRecordRepository) {
        this.busRepository = busRepository;
        this.boardingRecordRepository = boardingRecordRepository;
    }

    public Bus addBus(Bus bus) {
        return busRepository.save(bus);
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public List<Map<String, Object>> getBusOccupancyReport() {

        List<Bus> buses = busRepository.findAll();
        List<Object[]> boardingCounts =
                boardingRecordRepository.getBusWiseBoardingCount();

        Map<String, Long> countMap = new HashMap<>();

        for (Object[] row : boardingCounts) {
            countMap.put((String) row[0], (Long) row[1]);
        }

        List<Map<String, Object>> report = new ArrayList<>();

        for (Bus bus : buses) {

            long boarded = countMap.getOrDefault(bus.getBusNumber(), 0L);
            int capacity = bus.getCapacity();
            long availableSeats = Math.max(0, capacity - boarded);

            double percentage = capacity > 0
                    ? (boarded * 100.0) / capacity
                    : 0;

            Map<String, Object> data = new LinkedHashMap<>();

            data.put("busNumber", bus.getBusNumber());
            data.put("routeName", bus.getRouteName());
            data.put("capacity", capacity);
            data.put("boarded", boarded);
            data.put("availableSeats", availableSeats);
            data.put("occupancyPercentage", Math.round(percentage * 100.0) / 100.0);

            report.add(data);
        }

        return report;
    }
}
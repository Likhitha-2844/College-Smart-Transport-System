package com.college.smarttransport.controller;

import com.college.smarttransport.entity.Bus;
import com.college.smarttransport.service.BusService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/buses")
@CrossOrigin(origins = "*")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    @PostMapping
    public Bus addBus(@RequestBody Bus bus) {
        return busService.addBus(bus);
    }

    @GetMapping
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }

    @GetMapping("/occupancy")
    public List<Map<String, Object>> getBusOccupancyReport() {
        return busService.getBusOccupancyReport();
    }
}
package com.college.smarttransport.controller;

import com.college.smarttransport.entity.BusPass;
import com.college.smarttransport.service.BusPassService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buspasses")
@CrossOrigin(origins = "*")
public class BusPassController {

    private final BusPassService busPassService;

    public BusPassController(BusPassService busPassService) {
        this.busPassService = busPassService;
    }

    // Create a bus pass
    @PostMapping
    public BusPass createBusPass(@RequestBody BusPass busPass) {
        return busPassService.createBusPass(busPass);
    }

    // Get all bus passes
    @GetMapping
    public List<BusPass> getAllBusPasses() {
        return busPassService.getAllBusPasses();
    }

    // Get bus passes by Student ID
    @GetMapping("/student/{studentId}")
    public List<BusPass> getBusPassesByStudentId(
            @PathVariable String studentId) {
        return busPassService.getBusPassesByStudentId(studentId);
    }

    // Repair QR codes
    @PostMapping("/repair-qr")
    public String repairQRCodes() {
        busPassService.repairMissingQRCodes();
        return "QR code repair completed successfully!";
    }
}
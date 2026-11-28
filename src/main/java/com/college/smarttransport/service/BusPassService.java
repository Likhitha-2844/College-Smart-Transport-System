package com.college.smarttransport.service;

import com.college.smarttransport.entity.BusPass;
import com.college.smarttransport.repository.BusPassRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusPassService {

    private final BusPassRepository busPassRepository;
    private final QrCodeService qrCodeService;

    public BusPassService(BusPassRepository busPassRepository,
                         QrCodeService qrCodeService) {
        this.busPassRepository = busPassRepository;
        this.qrCodeService = qrCodeService;
    }

    // Create a new bus pass with QR code
    public BusPass createBusPass(BusPass busPass) {

        String passNumber = "PASS" + System.currentTimeMillis();
        busPass.setPassNumber(passNumber);

        String qrText = "PASS:" + passNumber
                + "|STUDENT:" + busPass.getStudentId()
                + "|NAME:" + busPass.getStudentName()
                + "|BUS:" + busPass.getBusNumber()
                + "|ROUTE:" + busPass.getRouteName();

        String qrCode = qrCodeService.generateQRCode(qrText);
        busPass.setQrCode(qrCode);

        return busPassRepository.save(busPass);
    }

    // Get all bus passes
    public List<BusPass> getAllBusPasses() {
        return busPassRepository.findAll();
    }

    // Get bus passes for a specific student
    public List<BusPass> getBusPassesByStudentId(String studentId) {
        return busPassRepository.findByStudentId(studentId);
    }

    // Repair missing QR codes
    public void repairMissingQRCodes() {

        List<BusPass> passes = busPassRepository.findAll();

        for (BusPass pass : passes) {

            String qrCode = pass.getQrCode();

            if (qrCode == null
                    || qrCode.isBlank()
                    || qrCode.startsWith("QR-")) {

                String qrText = "PASS:" + pass.getPassNumber()
                        + "|STUDENT:" + pass.getStudentId()
                        + "|NAME:" + pass.getStudentName()
                        + "|BUS:" + pass.getBusNumber()
                        + "|ROUTE:" + pass.getRouteName();

                pass.setQrCode(
                        qrCodeService.generateQRCode(qrText)
                );

                busPassRepository.save(pass);
            }
        }
    }
}
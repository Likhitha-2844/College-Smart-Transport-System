package com.college.smarttransport.service;

import com.college.smarttransport.entity.BusPass;
import com.college.smarttransport.entity.Payment;
import com.college.smarttransport.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BusPassService busPassService;

    public PaymentService(PaymentRepository paymentRepository,
                          BusPassService busPassService) {
        this.paymentRepository = paymentRepository;
        this.busPassService = busPassService;
    }

    public Payment makePayment(Payment payment) {

        // Save payment
        Payment savedPayment = paymentRepository.save(payment);

        // Generate bus pass only when payment is successful
        if ("PAID".equalsIgnoreCase(payment.getPaymentStatus())) {

            BusPass busPass = new BusPass();

            busPass.setStudentId(payment.getStudentId());
            busPass.setStudentName(payment.getStudentName());
            busPass.setBusNumber(payment.getBusNumber());
            busPass.setRouteName(payment.getRouteName());

            busPass.setValidFrom(payment.getPaymentDate());
            busPass.setValidUntil("2027-09-17");

            busPass.setPaymentStatus("PAID");
            busPass.setPassStatus("ACTIVE");

            busPass.setQrCode("QR-" + payment.getPaymentId());

            // Automatically create the bus pass
            busPassService.createBusPass(busPass);
        }

        return savedPayment;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}
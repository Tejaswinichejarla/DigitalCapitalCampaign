
package com.digitalcapital.payment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.digitalcapital.payment.entity.Payment;
import com.digitalcapital.payment.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Create a new payment
    public Payment createPayment(Payment payment) {

        // Simulated payment processing
        payment.setStatus("SUCCESS");

        return paymentRepository.save(payment);
    }

    // Get all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get payment by ID
    public Payment getPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found with ID: " + id));
    }
}

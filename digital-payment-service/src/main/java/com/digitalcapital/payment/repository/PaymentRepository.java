package com.digitalcapital.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digitalcapital.payment.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
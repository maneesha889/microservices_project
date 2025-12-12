package com.codegnan.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.payment.models.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{

}

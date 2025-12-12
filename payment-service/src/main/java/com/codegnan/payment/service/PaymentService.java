package com.codegnan.payment.service;

import com.codegnan.payment.dto.PaymentRequestDTO;
import com.codegnan.payment.dto.PaymentResponseDTO;

public interface PaymentService {

	PaymentResponseDTO processPayment(PaymentRequestDTO request);
}

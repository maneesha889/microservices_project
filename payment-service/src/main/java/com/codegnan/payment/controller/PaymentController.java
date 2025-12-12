package com.codegnan.payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.payment.dto.PaymentRequestDTO;
import com.codegnan.payment.dto.PaymentResponseDTO;
import com.codegnan.payment.service.PaymentService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/payments")
@Slf4j
public class PaymentController {

	@Autowired
	private PaymentService paymentService;
	
	@PostMapping
	public PaymentResponseDTO makePayment(@RequestBody PaymentRequestDTO request) {
		log.info("PaymentController makePayment {}",request.getUserId());
		return paymentService.processPayment(request);
	}
}

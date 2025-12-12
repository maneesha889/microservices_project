package com.codegnan.payment.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.payment.dto.PaymentRequestDTO;
import com.codegnan.payment.dto.PaymentResponseDTO;
import com.codegnan.payment.dto.UserDto;
import com.codegnan.payment.feignclients.UserFeignClient;
import com.codegnan.payment.models.Payment;
import com.codegnan.payment.repository.PaymentRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService{

	@Autowired
	private PaymentRepository paymentRepository;
	
	@Autowired
	private UserFeignClient userFeignClient;
	
	@Autowired
	private UserIntegrationService userIntegrationService; // Inject new Service
	

	@Override
	public PaymentResponseDTO processPayment(PaymentRequestDTO request) {
		log.info("PaymentServiceImpl processPayment {}",request.getUserId());
		UserDto userDto = userIntegrationService.fetchUser(request); // will trigger circuitbreaker
		log.info("PaymentServiceImpl User API Success {}",userDto.getEmailAddress());

		Payment payment = new Payment();
		BeanUtils.copyProperties(request, payment);
		payment.setStatus("SUCCESS");
		
		paymentRepository.save(payment);
		return mapToDto(payment,userDto);
	}

	private PaymentResponseDTO mapToDto(Payment payment,UserDto userDto) {
		log.info("PaymentResponseDTO returning API Response");
		PaymentResponseDTO response = new PaymentResponseDTO();
		BeanUtils.copyProperties(payment, response);
		response.setPaymentId(payment.getId());
		response.setUserDto(userDto);
		return response;
	}
	
	
}

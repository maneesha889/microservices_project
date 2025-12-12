package com.codegnan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.OrderResponseDTO;
import com.codegnan.dto.PlaceOrderRequestDTO;
import com.codegnan.service.OrderService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {

	@Autowired
	private OrderService orderService;

	@PostMapping
	public OrderResponseDTO placeOrder(@RequestBody PlaceOrderRequestDTO request) {
		log.info("OrderController placeOrder {}", request.getUserId());
		return orderService.placeOrder(request);
	}

	@PutMapping("/{orderId}/status/{status}")
	public void updateOrderStatus(@PathVariable Long orderId, @PathVariable String status) {
		log.info("OrderController updateOrderStatus");
		orderService.updateOrderStatus(orderId, status);
	}
	
	@GetMapping("/{orderId}")
	public OrderResponseDTO getOrder(@PathVariable Long orderId) {
		return orderService.getOrderById(orderId);
	}
	
}

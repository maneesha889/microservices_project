package com.codegnan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.ShippingRequestDTO;
import com.codegnan.dto.ShippingResponseDTO;
import com.codegnan.service.ShippingService;

@RestController
@RequestMapping("/shipping")
public class ShippingController {

	@Autowired
	private ShippingService shippingService;

	@PostMapping
	public ShippingResponseDTO shipOrder(@RequestBody ShippingRequestDTO request) {
		return shippingService.shipOrder(request);
	}
}

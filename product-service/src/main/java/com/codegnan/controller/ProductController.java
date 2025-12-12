package com.codegnan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.ProductRequestDto;
import com.codegnan.dto.ProductResponseDto;
import com.codegnan.service.ProductService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/products")
@Slf4j
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ProductResponseDto addProduct(@RequestBody ProductRequestDto product) {
		log.info("ProductController addProduct {} ",product.getName());
		return productService.addProduct(product);
	}
	
	@GetMapping("/{productId}")
	public ProductResponseDto getProduct(@PathVariable Long productId) {
		return productService.getProductById(productId);
	}
	
	@GetMapping("/exits/{productId}")
	public boolean isProductExits(@PathVariable Long productId) {
		log.info("ProductController isProductExits {}",productId);
		return productService.isProductExits(productId);
	}
	
}

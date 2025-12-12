package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.models.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	
}

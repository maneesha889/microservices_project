package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.models.ShippingInfo;

public interface ShippingRepository extends JpaRepository<ShippingInfo, Long>{

	ShippingInfo findByOrderId(Long orderId);
}

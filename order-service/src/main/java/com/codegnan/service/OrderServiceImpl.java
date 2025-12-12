package com.codegnan.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.dto.CartItemResponseDTO;
import com.codegnan.dto.OrderItemResponseDTO;
import com.codegnan.dto.OrderResponseDTO;
import com.codegnan.dto.PlaceOrderRequestDTO;
import com.codegnan.dto.ProductResponseDto;
import com.codegnan.dto.UserDto;
import com.codegnan.exceptions.ResourceNotFoundException;
import com.codegnan.feignclients.CartFeignClient;
import com.codegnan.feignclients.ProductFeignClient;
import com.codegnan.feignclients.UserFeignClient;
import com.codegnan.models.Order;
import com.codegnan.models.OrderItem;
import com.codegnan.repository.OrderRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private UserFeignClient userFeignClient;
	
	@Autowired
	private ProductFeignClient productFeignClient;
	
	@Autowired
	private CartFeignClient cartFeignClient;
	
	
	@Override
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO request) {
		
		UserDto userDto = validateUser(request.getUserId());
		
		if(userDto == null) {
			throw new ResourceNotFoundException("User not Found in DB");
		}
		
		List<CartItemResponseDTO> cartItems = fetchCartItems(request.getUserId());
		if(cartItems == null || cartItems.isEmpty()) {
			throw new ResourceNotFoundException("Cart is Empty");
		}
		
		BigDecimal totalPrice = calculateTotalPrice(cartItems);
		
		List<OrderItem> orderItems = buildOrderItems(cartItems);
		
		Order order = createOrder(request, totalPrice, orderItems);
		
		Order dbOrder = orderRepository.save(order);
		
		cartFeignClient.clearUserCart(request.getUserId());
		
		return mapToOrderResponse(dbOrder,userDto);
	}


	private OrderResponseDTO mapToOrderResponse(Order dbOrder, UserDto userDto) {
		OrderResponseDTO dto = new OrderResponseDTO();
		BeanUtils.copyProperties(dbOrder, dto,"items"); // Exclusde items to map manually
		dto.setOrderId(dbOrder.getId());
		dto.setUserDto(userDto);
		
		List<OrderItemResponseDTO> orderItemsResponse = dbOrder.getItems().stream().map(item -> {
			OrderItemResponseDTO itemDto = new OrderItemResponseDTO();
			BeanUtils.copyProperties(item, itemDto);
			return itemDto;
		}).collect(Collectors.toList());
		
		dto.setItems(orderItemsResponse);
		return dto;
	}


	private Order createOrder(PlaceOrderRequestDTO request, BigDecimal totalPrice, List<OrderItem> orderItems) {
		Order order = new Order();
		order.setUserId(request.getUserId());
		order.setTotalPrice(totalPrice);
		order.setStatus("PLACED");
		
		for(OrderItem item : orderItems) {
			item.setOrder(order);
		}
		
		order.setItems(orderItems);
		return order;
	}


	private List<OrderItem> buildOrderItems(List<CartItemResponseDTO> cartItems) {
		List<OrderItem> orderItems = new ArrayList<>();
		
		for(CartItemResponseDTO item : cartItems) {
			ProductResponseDto product = productFeignClient.getProduct(item.getProductId());
			OrderItem orderItem = new OrderItem();
			orderItem.setProductId(item.getProductId());
			orderItem.setQuantity(item.getQuantity());
			orderItem.setPrice(product.getPrice());
			orderItems.add(orderItem);
		}
		return orderItems;
		
	}

	private BigDecimal calculateTotalPrice(List<CartItemResponseDTO> cartItems) {
		BigDecimal total = BigDecimal.ZERO;
		
		for(CartItemResponseDTO item :cartItems) {
			ProductResponseDto product = productFeignClient.getProduct(item.getProductId());
			Integer quantity = item.getQuantity(); 
			BigDecimal individualPrice = product.getPrice().multiply(BigDecimal.valueOf(quantity));
			total = total.add(individualPrice);
		}
		return total;
		
	}


	private List<CartItemResponseDTO> fetchCartItems(Long userId) {
		return cartFeignClient.getCartByUserId(userId);
	}


	private UserDto validateUser(Long userId) {
		return userFeignClient.fetchUser(userId.intValue());
	}


	@Override
	public void updateOrderStatus(Long orderId, String status) {
		// TODO Auto-generated method stub
	}


	@Override
	public List<OrderResponseDTO> getOrdersByUser(Long userId) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public OrderResponseDTO getOrderById(Long orderId) {
		// TODO Auto-generated method stub
		return null;
	}

	
}

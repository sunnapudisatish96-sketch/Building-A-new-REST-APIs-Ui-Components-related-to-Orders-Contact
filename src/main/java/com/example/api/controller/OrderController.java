package com.example.api.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.Order;
import com.example.api.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor

public class OrderController {
	private final OrderRepository orderRepository;
	@GetMapping
	public List<Order>getAllOrders(){
		return orderRepository.findAll();
	}
	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable Long id) {
		return orderRepository.findById(id).orElse(null);
	}
	@PostMapping
	public Order createOrder(@RequestBody Order order) {
		order.setOrderDate(LocalDateTime.now());
		return orderRepository.save(order);
	}
	@PutMapping("/{id}")
	public Order UpdateOrder(@PathVariable Long id,@RequestBody Order orderDetails) {
			return orderRepository.findById(id).map(order-> {
				order.setProductName(orderDetails.getProductName());
				order.setQuantity(orderDetails.getQuantity());
				order.setPrice(orderDetails.getPrice());
				return orderRepository.save(order);
			}).orElse(null);
	}
		
	@DeleteMapping("/{id}")
	public void deleteOrder(@PathVariable Long id) {
		orderRepository.deleteById(id);
	}

}

package com.example.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.Order;
import com.example.api.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
	private final OrderService service;
	@PostMapping
	public Order placeOrder(@RequestBody Order order) {
		return service.placeOrder(order);
	}
	@GetMapping
	public List<Order> getOrders(){
		return service.getAllOrders();
	}

}

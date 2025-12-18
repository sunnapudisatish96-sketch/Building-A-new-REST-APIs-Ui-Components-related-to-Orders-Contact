package com.example3.restapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example3.restapi.entity.Order;
import com.example3.restapi.repository.OrderRepository;

@RestController
@RequestMapping("/api/admin/orders")

public class OrderController {
	@Autowired
	private OrderRepository orderRepo;
	@PostMapping
	public Order createOrder(@RequestBody Order order) {
		return orderRepo.save(order);
	}
	@GetMapping
	public List<Order>getAllOrders(){
		return orderRepo.findAll();
	}
	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable Long id) {
		return orderRepo.findById(id).orElse(null);
	}
	@PutMapping("/{id}")
	public Order updateOrder(@PathVariable Long id,@RequestBody Order order) {
		order.setOrderId(id);
		return orderRepo.save(order);
	}
	@DeleteMapping("/{id}")
	public String deleteOrder(@PathVariable Long id) {
		orderRepo.deleteById(id);
		return "Order deleted Successfully";
	}

}

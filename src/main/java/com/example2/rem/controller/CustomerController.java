package com.example2.rem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example2.rem.entity.Customer;
import com.example2.rem.entity.Order;
import com.example2.rem.repository.CustomerRepository;
import com.example2.rem.repository.OrderRepository;

@RestController
@RequestMapping("/api")
public class CustomerController {
	@Autowired
	private CustomerRepository customerRepo;
	@Autowired
	private OrderRepository orderRepo;
	@GetMapping("/customers")
	public List<Customer>getAllCustomer(){
		return customerRepo.findAll();
	}
	@PostMapping("/customers")
	public Customer addCustomer(@RequestBody Customer customer) {
		return customerRepo.save(customer);
	}
	@PostMapping("/orders/{CustomerId}")
	public Order addOrder(@PathVariable Long CustomerId,@RequestBody Order order) {
		Customer customer=customerRepo.findById(CustomerId).orElse(null);
		if(customer!=null) {
			order.setCustomer(customer);
			return orderRepo.save(order);
		}
		return null;
	}
}
//	@Autowired
//	private CustomerRepository customerRepo;
//	@Autowired
//	private OrderRepository orderRepo;
//	@GetMapping("/customers")
//	public List<Customer>getAllCustomer(){
//		return customerRepo.findAll();
//	}
//	@PostMapping("/customers")
//	public Customer addCustomer(@RequestBody Customer customer) {
//		return customerRepo.save(customer);
//	}
//	@PostMapping("/orders/{customerId}")
//	public Order addOrder(@PathVariable Long customerId,@RequestBody Order order) {
//		Customer customer=customerRepo.findById(customerId).orElse(null);
//		if(customer!=null) {
//			order.setCustomer(customer);
//			return orderRepo.save(order);
//	
//			
//		}
//		return null;
//	}
//
//}

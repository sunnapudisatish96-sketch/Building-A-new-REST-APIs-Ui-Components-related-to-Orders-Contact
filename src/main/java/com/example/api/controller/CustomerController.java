package com.example.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.CustomerRequest;
import com.example.api.entity.CustomerResponse;
import com.example.api.service.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/customers")
@RequiredArgsConstructor
public class CustomerController {
	private final CustomerService service;
	@PostMapping("/register")
	public ResponseEntity<CustomerResponse> register(@Valid @RequestBody CustomerRequest request){
		return ResponseEntity.ok(service.register(request));
	}
	@GetMapping
	public ResponseEntity<List<CustomerResponse>>getAll(){
		return ResponseEntity.ok(service.getAllCustomers());
	}

}

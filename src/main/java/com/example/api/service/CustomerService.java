package com.example.api.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.api.entity.Customer;
import com.example.api.entity.CustomerRequest;
import com.example.api.entity.CustomerResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {
	private final Map<String,Customer> emailMap=new HashMap<>();
	private final List<Customer>customers=new ArrayList<>();
	private final AtomicLong idGenerator=new AtomicLong(1);
	
	
	public CustomerResponse register (CustomerRequest request) {
		if(emailMap.containsKey(request.getEmail())) {
			 throw new IllegalArgumentException("Email already exists: " + request.getEmail());
		}
		Customer customer=Customer.builder()
				.id(idGenerator.getAndIncrement())
				.fullName(request.getFullName())
				.email(request.getEmail())
				.phone(request.getPhone())
				.address(request.getAddress())
				.build();
		customers.add(customer);
		emailMap.put( customer.getEmail(),customer);
		
		return CustomerResponse.builder()
				.id(customer.getId())
				.fullName(customer.getFullName())
				.email(customer.getEmail())
				.phone(customer.getPhone())
				.address(customer.getAddress())
				.build();
				
	}
	public List<CustomerResponse> getAllCustomers(){
		List<CustomerResponse> responseList=new ArrayList<>();
		for(Customer c:customers) {
			responseList.add(CustomerResponse.builder()
					.id(c.getId())
					.fullName(c.getFullName())
					.email(c.getEmail())
					.phone(c.getPhone())
					.address(c.getAddress())
					.build());
		}
		return responseList;
	}

}

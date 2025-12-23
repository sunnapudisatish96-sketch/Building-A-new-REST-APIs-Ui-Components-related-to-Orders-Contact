package com.example.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.api.entity.MenuItem;
import com.example.api.entity.Order;

@Service
public class OrderService {
	private final List<Order>orders=new ArrayList();
	public Order placeOrder(Order order) {
		double total=order.getItems()
				.stream()
				.mapToDouble(MenuItem::getPrice)
				.sum();
		
		order.setTotalAmount(total);
		orders.add(order);
		return order;
	}
		public List<Order> getAllOrders(){
			return orders;
		}
	}



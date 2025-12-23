package com.example.api.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
	private Long orderId;
	private String customerName;
	private List<MenuItem> items;
	private double totalAmount;

}

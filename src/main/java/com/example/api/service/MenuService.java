package com.example.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.api.entity.MenuItem;

@Service

public class MenuService {
	private final List<MenuItem> menuItems=new ArrayList<>();
	public MenuItem addMenuItem(MenuItem item) {
		menuItems.add(item);
		return item;
	}
	public List<MenuItem>getMenuByRestaurant(Long restaurantId){
		return menuItems.stream()
				.filter(i -> restaurantId.equals(i.getRestaurantId()))
				.toList();
	}
	public MenuItem getById(Long id) {
		return menuItems.stream()
				.filter(i->i.getId().equals(id))
				.findFirst()
				.orElse(null);
	}

}

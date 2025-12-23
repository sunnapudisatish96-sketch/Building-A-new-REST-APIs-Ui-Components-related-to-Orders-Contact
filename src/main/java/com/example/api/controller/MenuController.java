package com.example.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.MenuItem;
import com.example.api.service.MenuService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor

public class MenuController {
	private final MenuService service;
	@PostMapping
	public MenuItem add(@RequestBody MenuItem item) {
		return service.addMenuItem(item);
	}
	@GetMapping("/{restaurantId}")
	public List<MenuItem> getMenu(@PathVariable Long restaurantId){
		return service.getMenuByRestaurant(restaurantId);
	}

}

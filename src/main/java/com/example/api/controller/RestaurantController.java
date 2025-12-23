package com.example.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.Restaurant;
import com.example.api.service.RestaurantService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor
public class RestaurantController {
	private final RestaurantService service;
	@PostMapping
	public Restaurant add(@RequestBody Restaurant restaurant) {
		return  service.addRestaurant(restaurant);
	}
	@GetMapping
	public List<Restaurant> getAll(){
		return service.getAllRestaurants();
	}

}

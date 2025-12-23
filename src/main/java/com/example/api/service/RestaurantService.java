package com.example.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.api.entity.Restaurant;

@Service
public class RestaurantService {

    private final List<Restaurant> restaurants = new ArrayList<>();

    public Restaurant addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);   
        return restaurant;
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurants;
    }
}

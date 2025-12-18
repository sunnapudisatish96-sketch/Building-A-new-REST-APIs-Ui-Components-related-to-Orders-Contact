package com.example2.rem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example2.rem.entity.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {

}

package com.example2.rem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example2.rem.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long>{

}

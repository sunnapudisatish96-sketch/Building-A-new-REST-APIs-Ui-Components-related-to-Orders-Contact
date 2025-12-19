package com.example.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.api.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact,Long> {

}

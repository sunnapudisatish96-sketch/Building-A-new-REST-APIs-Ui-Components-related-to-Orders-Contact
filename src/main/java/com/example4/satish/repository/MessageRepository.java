package com.example4.satish.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example4.satish.entity.Message;

public interface MessageRepository extends JpaRepository<Message,Long>{

}

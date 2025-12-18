package com.example4.satish.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example4.satish.entity.Message;
import com.example4.satish.repository.MessageRepository;

@RestController
@RequestMapping("/api/admin/messages")

public class MessageController {
	@Autowired
	private MessageRepository messageRepo;
	@PostMapping
	public Message createMessage(@RequestBody Message message) {
		return messageRepo.save(message);
	}
	@GetMapping
	public List<Message>getAllMessages(){
		return messageRepo.findAll();
	}
	@GetMapping("/{id}")
	public Message getMessageById(@PathVariable Long id) {
		return messageRepo.findById(id).orElse(null);
	}
	@PutMapping("/{id}")
	public Message updateMessage(@PathVariable Long id,@RequestBody Message message) {
		message.setId(id);
		return messageRepo.save(message);
	}
	@DeleteMapping("/{id}")
	public String deleteMessage(@PathVariable Long id) {
		messageRepo.deleteById(id);
		return "Message deleted successfully";
		
	}

}

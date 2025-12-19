package com.example.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.Contact;
import com.example.api.repository.ContactRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor

public class ContactController {
	private final ContactRepository contactRepository;
	@GetMapping
	public List<Contact>getAllContacts(){
		return contactRepository.findAll();
	}
	@GetMapping("/{id}")
	public Contact getContactById(@PathVariable Long id) {
		return contactRepository.findById(id).orElse(null);
		
	}
	@PostMapping
	public Contact createContact(@RequestBody Contact contact) {
		return contactRepository.save(contact);
	}
	@PutMapping("/{id}")
	public Contact UpdateContact(@PathVariable Long id,@RequestBody Contact contactDetails) {
		return contactRepository.findById(id).map(contact->{
			contact.setName(contactDetails.getName());
			contact.setEmail(contactDetails.getEmail());
			contact.setPhone(contactDetails.getPhone());
			return contactRepository.save(contact);
		}).orElse(null);
	}
	@DeleteMapping("/{id}")
	public void deleteContact(@PathVariable Long id) {
		contactRepository.deleteById(id);
	}

}

package com.example.api.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {
	@NotBlank
	private String fullName;
	
	@Email
	@NotBlank
	private String email;
	private String phone;
	
	@NotBlank
	private String address;

}

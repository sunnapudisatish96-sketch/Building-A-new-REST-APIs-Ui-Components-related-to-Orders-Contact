package com.example3.restapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class OrderItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long Itemid;
	
	private String productname;
	private int quantity;
	
	public Long getItemId() {
		return Itemid;
	}
	public void setItemId(Long Itemid) {
		this.Itemid=Itemid;
	}
	public String getProductName() {
		return productname;
	}
	public void setProductName(String productname) {
		this.productname=productname;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity=quantity;
	}
	
}

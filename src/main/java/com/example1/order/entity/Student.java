package com.example1.order.entity;

public class Student {
	private int id;
	private String name;
	private String section;
	private String assignment;

	public Student() {
	}

	public Student(int id, String name, String section, String assignment) {
		this.id = id;
		this.name = name;
		this.section = section;
		this.assignment = assignment;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	}

	public String getAssignment() {
		return assignment;
	}

	public void setAssignment(String assignment) {
		this.assignment = assignment;
	}
}

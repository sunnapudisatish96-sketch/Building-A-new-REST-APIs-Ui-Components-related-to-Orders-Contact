package com.example1.api.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example1.order.entity.Student;

@RestController
public class StudentController {
	private List<Student>students=new ArrayList<>(Arrays.asList(
			new Student(1,"Satish","A","printNumber"),
			new Student(2,"Ramesh","B","Sum Of Arrays"),
			new Student(3,"Ravi","A","Reverse String"),
			new Student(4,"Anu","C","Print Number")
			));
	@GetMapping("/students")
	public List<Student>getStudents(){
		return students;
	}
	@PostMapping("/students")
	public Student addStudent(Student student) {
		 students.add(student);
		 return student;
	}
}
//	public List<Student>getStudents(){
//		return students;
//	}
//	public Student addStudent(Student student) {
//		students.add(student);
//		return student;
//	}
//			
//	
//}

  
//    private List<Student> students = new ArrayList<>(Arrays.asList(
//            new Student(1, "Satish", "A", "Print Number"),
//            new Student(2, "Ramesh", "B", "Sum of Arrays"),
//            new Student(3, "Ravi", "A", "Reverse String"),
//            new Student(4, "Anu", "C", "Print Number")
//    ));
//
//    @GetMapping("/students")
//    public List<Student> getStudents() {
//        return students;
//    }
//
//
//    @PostMapping("/students")
//    public Student addStudent(@RequestBody Student student) {
//        students.add(student); 
//        return student;        
//    }
//}

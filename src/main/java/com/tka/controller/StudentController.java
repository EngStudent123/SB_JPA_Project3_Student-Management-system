package com.tka.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Student;
import com.tka.service.StudentService;

@RestController

public class StudentController {
	
	@Autowired
	private StudentService stdservice;

	@GetMapping("/test")
	public String testing() {
		return "Hello";
	}
	
	@GetMapping("/user-login")
	public String  userLogin(@RequestParam(required = false) String un , @RequestParam(required = false) String pwd ){
		return stdservice.userLogin(un , pwd);
	}
	
	@PostMapping("/add-std")
	public Student insertStudent(@RequestBody Student s) {
		return stdservice.insertStudent(s);
	}
	
	@GetMapping("/get-std-id/{id}")
	public Student getStudentById(@PathVariable int id) {
		return stdservice.getStudentById(id);
	}
	
	@GetMapping("/get-std-name/{name}")
	public Student getStudentByName(@PathVariable String name) {
		return stdservice.getStudentByName(name);
	}
	
	
	@GetMapping("get-all-std")
	public List<Student> getAllStudent(){
		System.out.println("inside controller");
		return stdservice.getAllStudent();
	}
	
	
	
	@GetMapping("/get-std-course/{course}")
	public List<Student> getStudentByCourse(@PathVariable String course) {
		return stdservice.getStudentByCourse(course);
	}
	
	@GetMapping("/get-topper")
	public Student getTopperStd() {
		return stdservice.getTopperStd();
	}
	
	@GetMapping("/get-sec-topper")
	public Student getSecondTopperStd() {
		return stdservice.getSecondTopperStd();
	}
	
	@PutMapping("/update-std")
	public Student updateStd(@RequestBody Student  std){
		return stdservice.updateStd(std);
	}
	
	
	@DeleteMapping("delete-std/{id}")
	public String deleteStdById(@PathVariable int id) {
		return stdservice.deleteStdById(id);
	}
	
}

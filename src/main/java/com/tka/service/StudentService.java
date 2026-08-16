package com.tka.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.StudentDao;
import com.tka.entity.Student;

@Service
public class StudentService {
	@Autowired
	private StudentDao stddao;

//all student
	public List<Student> getAllStudent() {
		System.out.println("inside service");
		List<Student> allstd = stddao.findAll();

		return allstd;
	}

	// add student
	public Student insertStudent(Student s) {
		if (s == null) {
			throw new RuntimeException("student cannot be empty...!");
		}

		if (s.getFullname() == null) {
			throw new RuntimeException("student name cannot be null...!");
		}

		if (s.getCourse() == null) {
			throw new RuntimeException("student course cannot be empty...!");
		}

		if (s.getClass() == null) {
			throw new RuntimeException("student class cannot be empty...!");
		}

		if (s.getCity() == null) {
			throw new RuntimeException("student address cannot be empty...!");
		}

		if (s.getUsername() == null) {
			throw new RuntimeException("student username cannot be empty...!");
		}

		if (s.getPassword() == null) {
			throw new RuntimeException("please set passward...!");
		}

		if (s.getPercentage() < 0 || s.getPercentage() > 100) {
			throw new RuntimeException("Invalid perceentage...!");
		}

		stddao.save(s);

		return s;
	}

	// student by id
	public Student getStudentById(int id) {

		List<Student> list = stddao.findAll();
		for (Student s : list) {
			if (s.getId() == id) {
				return s;
			}
		}
		throw new RuntimeException("Id not found...!");
	}

	// student by name
	public Student getStudentByName(String name) {
		List<Student> list = stddao.findAll();

		for (Student s : list) {
			if (s.getFullname() != null && name.equalsIgnoreCase(s.getFullname())) {
				return s;
			}
		}
		throw new RuntimeException("name not found...!");
	}

// search student by course
	public List<Student> getStudentByCourse(String course) {
		List<Student> std_list = new ArrayList<>();

		List<Student> list = stddao.findAll();

		for (Student s : list) {
			if (s.getCourse() != null && course.equalsIgnoreCase(s.getCourse())) {
				std_list.add(s);

			}
		}
		if (std_list.isEmpty()) {
			throw new RuntimeException("No student found in " + course);
		} else {
			return std_list;
		}
	}

	// get topper
	public Student getTopperStd() {
		List<Student> allStd = stddao.findAll();
		double highest = 0.0;
		Student s1 = null;
		for (Student s : allStd) {
			if (s.getPercentage() > highest) {
				highest = s.getPercentage();
				s1 = s;
			}
		}
		return s1;
	}

	// second topper
	public Student getSecondTopperStd() {

		List<Student> allStd = stddao.findAll();

		if (allStd.size() < 2) {
			throw new RuntimeException("at least two students are required....!");
		}

		Student topper = null;
		Student sec_topper = null;

		for (Student s : allStd) {
			if (topper == null || s.getPercentage() > topper.getPercentage()) {
				sec_topper = topper;
				topper = s;

			} else if (sec_topper == null || s.getPercentage() > sec_topper.getPercentage()) {
				sec_topper = s;

			}
		}
		System.out.println("second :" + sec_topper);
		return sec_topper;
	}

	// update student
	public Student updateStd(Student s) {

		Student std = stddao.findById(s.getId()).orElse(null);
		if (std == null) {
			throw new RuntimeException("No student found of such id...!");
		}

		stddao.save(s);

		return s;
	}

	// delete student by id
	public String deleteStdById(int id) {

		Student std = stddao.findById(id).orElse(null);
		if (std == null) {
			throw new RuntimeException("No student found of such id...!");
		}

		stddao.deleteById(id);
		return "Student Deleted Successfully....!";
	}

	public String userLogin(String un, String pwd) {
		if (un == null || pwd == null) {
			throw new RuntimeException("Username and passward cannot be null.....!");
		}

		List<Student> allstd = stddao.findAll();

		for (Student s : allstd) {
			if (un.equalsIgnoreCase(s.getUsername()) && pwd.equals(s.getPassword())) {
				return "Login Successfull....!";
			}
		}

		return "Please register first";
	}

}

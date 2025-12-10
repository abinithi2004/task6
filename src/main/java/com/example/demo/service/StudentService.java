package com.example.demo.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.bean.Department;
import com.example.demo.bean.Student;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.StudentRepository;
@Service
public class StudentService {
@Autowired
private StudentRepository srepo;
private DepartmentRepository drepo;
public Student updatePhone(Long id, String phone) {
	Student s=srepo.findById(id).orElseThrow();
	s.setPhone(phone);
	return srepo.save(s);
}
public Student updateStatus(Long id, boolean status) {
	Student s=srepo.findById(id).orElseThrow();
	s.setStatus(status);
	return  srepo.save(s);
}
public Student increaseMarks(Long id) {
	Student s=srepo.findById(id).orElseThrow();
	s.setMarks(s.getMarks()+5);
	return srepo.save(s);
}
public Student assignCourse(Long studentId, Long courseId) {
	Student s=srepo.findById(studentId).orElseThrow();
	// Course c=crepo.findById(courseId).orElseThrow();
  	Department d=drepo.findById(courseId).orElseThrow();
	s.setDepartment(d);
	return srepo.save(s);
}
public Student removeStudent(Student s) {
	return srepo.save(s);
}
public List<Student> getAdult(int age){
	return srepo.findByAgeGreaterThan(age);
}
public String deleteStudentById(Long id) {
	if(!srepo.existsById(id)) {
		return "Student Not Found";
	}
	srepo.deleteById(id);
	return "Deleted Successfully";
}
public Student updateEmail(Long id, String email) {
	Student s=srepo.findById(id).orElseThrow();
	s.setEmail(email);
	return srepo.save(s);
}
public List<Student> getStudentByDepartment(Long depId){
	return srepo.findByDepartmentId(depId);
}
public Student saveStudent(Student s) {
	return null;
}
public Student removeCourse(Long id) {
		return null;
}
}

package com.example.demo.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.bean.Student;
import com.example.demo.service.StudentService;
@RestController
@RequestMapping("/student")
public class StudentController {
@Autowired
private StudentService stserv;
public StudentController(StudentService stserv) {
	this.stserv=stserv;
}
@PutMapping("/phone/{id}")
public Student updatePhone(@PathVariable Long id,@PathVariable String phone) {
	return stserv.updatePhone(id, phone);
}
@PutMapping("/status/{id}")
public Student updateStatus(@PathVariable Long id,@RequestParam boolean status) {
	return stserv.updateStatus(id, status);
}
@PutMapping("/marks/{id}")
public Student addMarks(@PathVariable Long id) {
	return stserv.increaseMarks(id);
}
@PutMapping("/assign/{studentId}/{depId}")
public Student assignCourse(@PathVariable Long studentId, @PathVariable Long depId) {
	return stserv.assignCourse(studentId, depId);
}
@PutMapping("/remove/{id}")
public Student removeCourse(@PathVariable Long id) {
	return stserv.removeCourse(id);
}
@PostMapping("/save")
public Student save(@PathVariable Student s) {
	return stserv.saveStudent(s);
}
@GetMapping("/adult")
public List<Student> getAdults(){
	return stserv.getAdult(18);
}
@DeleteMapping("/{id}")
public String delete(@PathVariable Long id) {
	return stserv.deleteStudentById(id);
}
@PutMapping("/email/{id}")
public Student updateEmail(@PathVariable Long id,@RequestParam String email) {
	return stserv.updateEmail(id, email);
}
@GetMapping("/dept/{depId}")
public List<Student> byDept(@PathVariable Long deptId){
	return stserv.getStudentByDepartment(deptId);
}
}

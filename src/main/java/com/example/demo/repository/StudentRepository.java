package com.example.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.bean.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
  List<Student> findByAgeGreaterThan(int age);
  List<Student> findByDepartmentId(Long deptId);
}


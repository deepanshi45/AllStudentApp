package com.example.AllStudentApp.repository;



import com.example.AllStudentApp.model1.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}


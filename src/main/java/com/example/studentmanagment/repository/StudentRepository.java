package com.example.studentmanagment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagment.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
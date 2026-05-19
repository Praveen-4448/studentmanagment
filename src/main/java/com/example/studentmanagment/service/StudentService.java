package com.example.studentmanagment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagment.exception.StudentNotFoundException;
import com.example.studentmanagment.model.Student;
import com.example.studentmanagment.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    
    public Student getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));
    }

    
    public Student updateStudent(int id, Student student) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        existingStudent.setName(student.getName());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setAge(student.getAge());

        return repository.save(existingStudent);
    }

    
    public String deleteStudent(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        repository.delete(student);

        return "Student deleted successfully";
    }
}
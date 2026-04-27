package com.serge.event_booking.service;

import com.serge.event_booking.model.Student;
import com.serge.event_booking.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Optional<Student> getStudentById(String id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student findOrCreateStudent(String studentNumber, String studentName) {
        return studentRepository.findByStudentId(studentNumber)
                .orElseGet(() -> studentRepository.save(new Student(null, studentName, studentNumber)));
    }
}

package com.example.quanlysinhvien.service;

import com.example.quanlysinhvien.entity.Role;
import com.example.quanlysinhvien.entity.Student;
import com.example.quanlysinhvien.repository.RoleRepository;
import com.example.quanlysinhvien.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void registerStudent(Student student) {
        if (studentRepository.existsByUsername(student.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        student.setPassword(passwordEncoder.encode(student.getPassword()));
        
        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseGet(() -> roleRepository.save(new Role("STUDENT")));
        
        student.getRoles().add(studentRole);
        studentRepository.save(student);
    }
    
    public Student findByUsername(String username) {
        return studentRepository.findByUsername(username).orElse(null);
    }
}

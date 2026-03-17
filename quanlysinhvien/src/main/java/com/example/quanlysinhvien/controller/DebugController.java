package com.example.quanlysinhvien.controller;

import com.example.quanlysinhvien.repository.RoleRepository;
import com.example.quanlysinhvien.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class DebugController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/debug/users")
    public List<String> getUsers() {
        return studentRepository.findAll().stream()
                .map(s -> "User: " + s.getUsername() + ", Email: " + s.getEmail() + ", Roles: " + 
                    s.getRoles().stream().map(r -> r.getName()).collect(Collectors.joining(", ")))
                .collect(Collectors.toList());
    }

    @GetMapping("/debug/roles")
    public List<String> getRoles() {
        return roleRepository.findAll().stream()
                .map(r -> r.getName())
                .collect(Collectors.toList());
    }
}

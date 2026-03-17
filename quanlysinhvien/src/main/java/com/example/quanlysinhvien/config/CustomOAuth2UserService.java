package com.example.quanlysinhvien.config;

import com.example.quanlysinhvien.entity.Role;
import com.example.quanlysinhvien.entity.Student;
import com.example.quanlysinhvien.repository.RoleRepository;
import com.example.quanlysinhvien.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oauth2User = super.loadUser(userRequest);
        System.out.println("---------- GOOGLE ATTRIBUTES ----------");
        oauth2User.getAttributes().forEach((k, v) -> System.out.println(k + ": " + v));
        System.out.println("---------------------------------------");
        
        String email = oauth2User.getAttribute("email");
        System.out.println("Processing OAuth2 Login for email: " + email);

        Optional<Student> studentOptional = studentRepository.findByEmail(email);
        Student student;

        if (studentOptional.isPresent()) {
            student = studentOptional.get();
            System.out.println("Existing student found: " + student.getUsername());
        } else {
            System.out.println("Creating new student for email: " + email);
            student = new Student();
            student.setEmail(email);
            student.setUsername(email); // Use email as username
            student.setPassword(UUID.randomUUID().toString()); // Random password
            
            Role studentRole = roleRepository.findByName("STUDENT")
                    .orElseGet(() -> {
                        System.out.println("Creating missing STUDENT role");
                        return roleRepository.save(new Role("STUDENT"));
                    });
            student.getRoles().add(studentRole);
            studentRepository.save(student);
        }

        if (student.getRoles().isEmpty()) {
             System.out.println("Warning: Student has no roles!");
             Role studentRole = roleRepository.findByName("STUDENT")
                    .orElseGet(() -> roleRepository.save(new Role("STUDENT")));
             student.getRoles().add(studentRole);
             studentRepository.save(student);
        }

        return new DefaultOAuth2User(
                student.getRoles().stream()
                        .map(role -> {
                            System.out.println("Granting authority: " + role.getName());
                            return new SimpleGrantedAuthority(role.getName());
                        })
                        .collect(Collectors.toList()),
                oauth2User.getAttributes(),
                "email"
        );
    }
}

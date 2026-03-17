package com.example.quanlysinhvien.config;

import com.example.quanlysinhvien.entity.Category;
import com.example.quanlysinhvien.entity.Course;
import com.example.quanlysinhvien.entity.Role;
import com.example.quanlysinhvien.entity.Student;
import com.example.quanlysinhvien.repository.CategoryRepository;
import com.example.quanlysinhvien.repository.CourseRepository;
import com.example.quanlysinhvien.repository.RoleRepository;
import com.example.quanlysinhvien.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Collections;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final StudentRepository studentRepository;
    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository, StudentRepository studentRepository,
                           CategoryRepository categoryRepository, CourseRepository courseRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.studentRepository = studentRepository;
        this.categoryRepository = categoryRepository;
        this.courseRepository = courseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Init Roles
        Role adminRole = roleRepository.findByName("ADMIN").orElseGet(() -> roleRepository.save(new Role("ADMIN")));
        Role studentRole = roleRepository.findByName("STUDENT").orElseGet(() -> roleRepository.save(new Role("STUDENT")));

        // Init Admin User
        if (!studentRepository.existsByUsername("admin")) {
            Student admin = new Student();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@example.com");
            admin.setRoles(Collections.singleton(adminRole));
            studentRepository.save(admin);
        }

        // Init Categories
        if (categoryRepository.count() == 0) {
            Category it = new Category(); it.setName("Information Technology"); categoryRepository.save(it);
            Category biz = new Category(); biz.setName("Business"); categoryRepository.save(biz);
            
            // Init Courses
            if (courseRepository.count() == 0) {
                createCourse("Java Programming", it, 3, "Nguyen Van A", "https://img.freepik.com/free-vector/java-script-logo-concept_23-2148484401.jpg");
                createCourse("Database Management", it, 4, "Tran Thi B", "https://img.freepik.com/free-vector/database-concept-illustration_114360-143.jpg");
                createCourse("Microeconomics", biz, 3, "Le Van C", "https://img.freepik.com/free-vector/economy-concept-illustration_114360-2016.jpg");
                createCourse("Spring Boot MVC", it, 3, "Pham Van D", "https://img.freepik.com/free-vector/spring-flower-background-hand-drawn-style_23-2148419641.jpg");
                createCourse("Web Development", it, 3, "Hoang Thi E", "https://img.freepik.com/free-vector/web-development-programmer-engineering-and-coding-website-on-augmented-reality-interface-screens_548887-110.jpg");
                createCourse("Marketing Fundamentals", biz, 3, "Do Van F", "https://img.freepik.com/free-vector/digital-marketing-concept-illustration_114360-642.jpg");
            }
        }
    }

    private void createCourse(String name, Category cat, int credits, String lecturer, String img) {
        Course c = new Course();
        c.setName(name);
        c.setCategory(cat);
        c.setCredits(credits);
        c.setLecturer(lecturer);
        c.setImage(img);
        courseRepository.save(c);
    }
}

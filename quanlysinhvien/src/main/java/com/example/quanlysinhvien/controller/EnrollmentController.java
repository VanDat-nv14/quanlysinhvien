package com.example.quanlysinhvien.controller;

import com.example.quanlysinhvien.entity.Course;
import com.example.quanlysinhvien.entity.Enrollment;
import com.example.quanlysinhvien.entity.Student;
import com.example.quanlysinhvien.service.CourseService;
import com.example.quanlysinhvien.service.EnrollmentService;
import com.example.quanlysinhvien.service.StudentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/enroll")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentController(EnrollmentService enrollmentService, StudentService studentService, CourseService courseService) {
        this.enrollmentService = enrollmentService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @PostMapping("/add")
    public String enrollInCourse(@RequestParam Long courseId, @AuthenticationPrincipal UserDetails userDetails) {
        Student student = studentService.findByUsername(userDetails.getUsername());
        Course course = courseService.findById(courseId);
        
        if (student != null && course != null) {
            try {
                enrollmentService.enroll(student, course);
            } catch (RuntimeException e) {
                return "redirect:/home?error=" + e.getMessage();
            }
        }
        return "redirect:/enroll/my-courses";
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Student student = studentService.findByUsername(userDetails.getUsername());
        List<Enrollment> enrollments = enrollmentService.getStudentEnrollments(student);
        model.addAttribute("enrollments", enrollments);
        return "my-courses";
    }
}

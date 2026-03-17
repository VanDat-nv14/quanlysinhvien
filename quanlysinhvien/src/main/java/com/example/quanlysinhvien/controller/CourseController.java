package com.example.quanlysinhvien.controller;

import com.example.quanlysinhvien.entity.Course;
import com.example.quanlysinhvien.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping({"/", "/home", "/courses"})
    public String home(Model model,
                       @RequestParam(name = "name", required = false) String name,
                       @RequestParam(name = "page", defaultValue = "0") int page) {
        int size = 5;
        Page<Course> coursePage = courseService.searchCourses(name, page, size);
        
        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("name", name);
        
        return "home";
    }
}

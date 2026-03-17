package com.example.quanlysinhvien.service;

import com.example.quanlysinhvien.entity.Course;
import com.example.quanlysinhvien.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Page<Course> getAllCourses(int page, int size) {
        return courseRepository.findAll(PageRequest.of(page, size));
    }

    public Page<Course> searchCourses(String name, int page, int size) {
        if (name == null || name.isEmpty()) {
            return getAllCourses(page, size);
        }
        return courseRepository.findByNameContainingIgnoreCase(name, PageRequest.of(page, size));
    }

    public Course findById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void save(Course course) {
        courseRepository.save(course);
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}

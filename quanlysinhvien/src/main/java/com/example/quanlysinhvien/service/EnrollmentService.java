package com.example.quanlysinhvien.service;

import com.example.quanlysinhvien.entity.Course;
import com.example.quanlysinhvien.entity.Enrollment;
import com.example.quanlysinhvien.entity.Student;
import com.example.quanlysinhvien.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public void enroll(Student student, Course course) {
        // Check if already enrolled
        boolean alreadyEnrolled = enrollmentRepository.findByStudent(student).stream()
                .anyMatch(e -> e.getCourse().getId().equals(course.getId()));
        
        if (alreadyEnrolled) {
            throw new RuntimeException("You are already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnroll_date(LocalDate.now());
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getStudentEnrollments(Student student) {
        return enrollmentRepository.findByStudent(student);
    }
}

package com.example.quanlysinhvien.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "courses")
@Getter
@Setter
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String image;

    private Integer credits;

    private String lecturer;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}

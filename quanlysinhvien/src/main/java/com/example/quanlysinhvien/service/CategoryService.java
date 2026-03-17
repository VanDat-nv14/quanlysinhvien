package com.example.quanlysinhvien.service;

import com.example.quanlysinhvien.entity.Category;
import com.example.quanlysinhvien.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}

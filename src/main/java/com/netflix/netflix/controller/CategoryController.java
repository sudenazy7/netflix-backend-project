package com.netflix.netflix.controller;

import com.netflix.netflix.repository.CategoryRepository;
import com.netflix.netflix.entity.Category;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /* 2. Content count by category */
    @GetMapping("/content-count")
    public List<Object[]> getContentCountByCategory() {
        return categoryRepository.countContentsByCategory();
    }

    /* (Opsiyonel) All categories */
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}

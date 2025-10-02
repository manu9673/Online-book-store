package com.bookstore.service;

import com.bookstore.dto.CategoryDto;
import com.bookstore.entity.Category;
import com.bookstore.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryDto createCategory(CategoryDto dto) {
        Category category = new Category();
        category.setName(dto.getName());
        category = categoryRepository.save(category);
        dto.setId(category.getId());
        return dto;
    }

    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll()
            .stream()
            .map(c -> new CategoryDto(c.getId(), c.getName()))
            .collect(Collectors.toList());
    }


    public CategoryDto getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return new CategoryDto(category.getId(), category.getName());
    }

    public CategoryDto updateCategory(Long id, CategoryDto dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setName(dto.getName());
        category = categoryRepository.save(category);
        return new CategoryDto(category.getId(), category.getName());
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}

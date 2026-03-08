package com.example.J2EE_BaiTap05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.J2EE_BaiTap05.model.Category;
import com.example.J2EE_BaiTap05.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Lấy tất cả category
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Lưu category
    public void save(Category category) {
        categoryRepository.save(category);
    }

    // Lấy category theo id
    public Category getById(Integer id) {
        return categoryRepository.findById(id).orElse(null);
    }

    // Xóa category
    public void deleteById(Integer id) {
        categoryRepository.deleteById(id);
    }
}
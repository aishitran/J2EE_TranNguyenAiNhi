package com.example.J2EE_BaiTap03.Service;

import com.example.J2EE_BaiTap03.Model.Category;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    private List<Category> categories = new ArrayList<>();
    private int nextId = 1;

    @PostConstruct
    public void initData() {

        categories.add(new Category(1, "Tiểu thuyết"));
        categories.add(new Category(2, "Giáo dục"));
        categories.add(new Category(3, "Kỹ năng sống"));

        nextId = 4;
    }

    // ================= LIST =================
    public List<Category> getAllCategories() {
        return categories;
    }

    // ================= GET BY ID =================
    public Category getCategoryById(int id) {
        return categories.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // ================= ADD =================
    public void addCategory(Category category) {
        category.setId(nextId++);
        categories.add(category);
    }

    // ================= UPDATE =================
    public void updateCategory(int id, Category updatedCategory) {
        for (Category c : categories) {
            if (c.getId() == id) {
                c.setName(updatedCategory.getName());
                return;
            }
        }
    }

    // ================= DELETE =================
    public void deleteCategory(int id) {
        categories.removeIf(c -> c.getId() == id);
    }
}

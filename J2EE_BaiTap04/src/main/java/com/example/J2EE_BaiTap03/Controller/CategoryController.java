package com.example.J2EE_BaiTap03.Controller;

import com.example.J2EE_BaiTap03.Model.Category;
import com.example.J2EE_BaiTap03.Service.BookService;
import com.example.J2EE_BaiTap03.Service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private BookService bookService;

    // ================= LIST =================
    @GetMapping("/categories")
    public String showCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories";
    }

    // ================= ADD =================

    @GetMapping("/categories/add")
    public String showAddForm(Model model) {
        model.addAttribute("category", new Category());
        return "add-category";
    }

    @PostMapping("/categories/add")
    public String addCategory(@ModelAttribute Category category) {
        categoryService.addCategory(category);
        return "redirect:/categories";
    }

    // ================= EDIT =================

    @GetMapping("/categories/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Category category = categoryService.getCategoryById(id);
        model.addAttribute("category", category);
        return "edit-category";
    }

    @PostMapping("/categories/edit/{id}")
    public String updateCategory(@PathVariable int id,
                                 @ModelAttribute Category updatedCategory) {

        categoryService.updateCategory(id, updatedCategory);
        return "redirect:/categories";
    }

    // ================= DELETE =================

    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable int id, Model model) {

        Category category = categoryService.getCategoryById(id);

        if (category != null && bookService.existsByCategory(category.getName())) {
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("error",
                    "Không thể xóa! Thể loại đang có sách sử dụng.");
            return "categories";
        }

        categoryService.deleteCategory(id);
        return "redirect:/categories";
    }
}

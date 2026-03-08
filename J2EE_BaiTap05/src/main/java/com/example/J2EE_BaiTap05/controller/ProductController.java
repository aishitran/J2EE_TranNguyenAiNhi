package com.example.J2EE_BaiTap05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.J2EE_BaiTap05.model.Product;
import com.example.J2EE_BaiTap05.model.Category;
import com.example.J2EE_BaiTap05.service.ProductService;
import com.example.J2EE_BaiTap05.service.CategoryService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    // LIST PRODUCT
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "product/list";
    }

    // FORM ADD
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/add";
    }

    // SAVE PRODUCT
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {

        Category category = categoryService.getById(product.getCategory().getId());
        product.setCategory(category);

        productService.save(product);

        return "redirect:/products";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        productService.deleteById(id);
        return "redirect:/products";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Integer id, Model model) {

        Product product = productService.getById(id);

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "product/add";
    }
}
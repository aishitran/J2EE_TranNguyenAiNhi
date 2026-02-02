package com.example.J2EE_BaiTap03.Controller;

import com.example.J2EE_BaiTap03.Model.Book;
import com.example.J2EE_BaiTap03.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.J2EE_BaiTap03.Service.CategoryService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;
    @Autowired
    private CategoryService categoryService;


    // ================= API JSON =================
    @ResponseBody
    @GetMapping("/api/books")
    public List<Book> getAllBooksApi() {
        return bookService.getAllBooks();
    }

    // ================= THYMELEAF =================

    // Danh sách sách
    @GetMapping("/books")
    public String showBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    // Form thêm sách
    @GetMapping("/books/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());

        model.addAttribute("categories", categoryService.getAllCategories());

        return "add-book";
    }


    // Submit thêm sách
    @PostMapping("/books/add")
    public String addBook(@Valid @ModelAttribute Book book,
                        BindingResult result,
                        @RequestParam("imageFile") MultipartFile file,
                        Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "add-book";
        }

        if (file.isEmpty()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "add-book";
        }

        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            // Đường dẫn lưu ảnh
            Path uploadPath = Paths.get("F:/J2EE/J2EE_BaiTap03/uploads/");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName));

            book.setImageName(fileName);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Save Book
        bookService.addBook(book);

        return "redirect:/books";
    }


    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {

        Book book = bookService.getBookById(id);

        model.addAttribute("book", book);

        model.addAttribute("categories", categoryService.getAllCategories());

        return "edit-book";
    }


    // Submit sửa sách
    @PostMapping("/books/edit/{id}")
    public String updateBook(@PathVariable int id,
                            @ModelAttribute Book updatedBook,
                            @RequestParam("imageFile") MultipartFile file) {

        Book oldBook = bookService.getBookById(id);

        try {
            if (!file.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

                Path uploadPath = Paths.get("F:/J2EE/J2EE_BaiTap03/uploads/");
                Files.copy(file.getInputStream(), uploadPath.resolve(fileName));

                updatedBook.setImageName(fileName);
            } else {
                updatedBook.setImageName(oldBook.getImageName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        bookService.updateBook(id, updatedBook);

        return "redirect:/books";
    }

    // Xóa sách
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}

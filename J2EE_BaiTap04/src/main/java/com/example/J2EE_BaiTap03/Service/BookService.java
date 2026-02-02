package com.example.J2EE_BaiTap03.Service;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import com.example.J2EE_BaiTap03.Model.Book;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private int nextId = 1;

    @PostConstruct
    public void initData() {

        books.add(new Book(
                1,
                "Dế Mèn Phiêu Lưu Ký",
                "Tô Hoài",
                50000,
                "Tiểu thuyết",
                "default.jpg"
        ));

        books.add(new Book(
                2,
                "Số Đỏ",
                "Vũ Trọng Phụng",
                75000,
                "Văn học Việt Nam",
                "default.jpg"
        ));

        books.add(new Book(
                3,
                "Tắt Đèn",
                "Ngô Tất Tố",
                65000,
                "Giáo dục",
                "default.jpg"
        ));

        nextId = 4;
    }

    // ================= CRUD =================

    // Get all books
    public List<Book> getAllBooks() {
        return books;
    }

    // Get book by ID
    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Add book (auto ID)
    public void addBook(Book book) {
        book.setId(nextId);
        nextId++;

        books.add(book);
    }

    // Update book
    public boolean updateBook(int id, Book updatedBook) {
        for (Book book : books) {
            if (book.getId() == id) {

                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());

                book.setPrice(updatedBook.getPrice());
                book.setCategory(updatedBook.getCategory());

                return true;
            }
        }
        return false;
    }

    // Delete book
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }

    // Điều kiện xóa của Category
    public boolean existsByCategory(String categoryName) {
        return books.stream()
                .anyMatch(book -> book.getCategory().equalsIgnoreCase(categoryName));
    }
}

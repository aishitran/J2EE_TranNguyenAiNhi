package com.example.J2EE_BaiTap02.Service;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import com.example.J2EE_BaiTap02.Model.Book;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private int nextId = 1;

    @PostConstruct
    public void initData() {
        books.add(new Book(1, "Dế Mèn Phiêu Lưu Ký", "Tô Hoài"));
        books.add(new Book(2, "Số Đỏ", "Vũ Trọng Phụng"));
        books.add(new Book(3, "Tắt Đèn", "Ngô Tất Tố"));
        nextId = 4;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addBook(Book book) {
        book.setId(nextId);
        nextId++;

        books.add(book);
    }

    // Update Book
    public boolean updateBook(int id, Book updatedBook) {
        for (Book book : books) {
            if (book.getId() == id) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                return true;
            }
        }
        return false;
    }

    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}

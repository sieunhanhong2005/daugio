package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class BookController {

    private List<Book> books = Arrays.asList(
            new Book(1, "Java Core", "Author A", 200000),
            new Book(2, "Spring MVC", "Author B", 350000),
            new Book(3, "Hibernate", "Author C", 400000),
            new Book(4, "Microservices", "Author D", 250000)
    );

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        model.addAttribute("title", "Danh sách sách");
        return "books";
    }

    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable int id, Model model) {
        for (Book b : books) {
            if (b.getId() == id) {
                model.addAttribute("book", b);
                break;
            }
        }
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }
}
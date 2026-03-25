package com.klu.skill6.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.klu.skill6.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1. Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2. Count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3. Price
    @GetMapping("/price")
    public double price() {
        return 299.99;
    }

    // 4. Books list
    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Java", "Spring", "Python");
    }

    // 5. Book by ID
    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Book details for ID: " + id;
    }

    // 6. Search
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching book: " + title;
    }

    // 7. Author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by: " + name;
    }

    // 8. Add Book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully";
    }

    // 9. View Books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}

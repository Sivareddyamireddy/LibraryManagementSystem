package com.library.LibraryManagementSystem.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.library.LibraryManagementSystem.service.LibraryService;
import com.library.LibraryManagementSystem.model.Book;
import com.library.LibraryManagementSystem.model.Member;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping("/books")
    public List<Book> getBooks() {
        return libraryService.getAllBooks();
    }

    @PostMapping("/books")
    public String addBook(@RequestBody Book book) {
        libraryService.addBook(book);
        return "Book added successfully.";
    }

    @PostMapping("/members")
    public String addMember(@RequestBody Member member) {
        libraryService.addMember(member);
        return "Member added successfully.";
    }

    @PostMapping("/issue/{bookId}")
    public String issueBook(@PathVariable int bookId) {
        return libraryService.issueBook(bookId);
    }

    @PostMapping("/return/{bookId}")
    public String returnBook(@PathVariable int bookId) {
        return libraryService.returnBook(bookId);
    }
}
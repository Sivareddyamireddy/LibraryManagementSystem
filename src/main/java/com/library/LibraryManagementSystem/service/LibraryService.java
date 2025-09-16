package com.library.LibraryManagementSystem.service;

import org.springframework.stereotype.Service;
import com.library.LibraryManagementSystem.model.Book;
import com.library.LibraryManagementSystem.model.Member;
import java.util.*;

@Service
public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public List<Book> getAllBooks() { return books; }
    public List<Member> getAllMembers() { return members; }

    public void addBook(Book book) { books.add(book); }
    public void addMember(Member member) { members.add(member); }

    public String issueBook(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId && !b.isIssued()) {
                b.setIssued(true);
                return "Book issued successfully.";
            }
        }
        return "Book not found or already issued.";
    }

    public String returnBook(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId && b.isIssued()) {
                b.setIssued(false);
                return "Book returned successfully.";
            }
        }
        return "Book not found or not issued.";
    }
}

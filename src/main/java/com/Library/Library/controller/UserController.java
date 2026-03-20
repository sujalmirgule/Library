package com.Library.Library.controller;

import com.Library.Library.models.Book;
import com.Library.Library.repositories.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class UserController {

    @Autowired
    BookRepo bookRepo;

    // ✅ ADD BOOK
    @PostMapping("/add-book")
    public String addBook(@RequestBody Book book){

        System.out.println("ADD API HIT 🔥");

        bookRepo.save(book);

        System.out.println("BOOK SAVED ✅");

        return "Book Added Successfully";
    }

    // ✅ GET ALL BOOKS
    @GetMapping("/books")
    public List<Book> getAllBooks(){

        System.out.println("FETCH ALL BOOKS 📚");

        return bookRepo.findAll();
    }

    // ✅ DELETE BOOK
    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id){

        System.out.println("DELETE ID: " + id);

        bookRepo.deleteById(id);

        System.out.println("DELETED SUCCESS ✅");

        return "Deleted Successfully";
    }

    // ✅ UPDATE (ONLY BOOK + DATES)
    @PutMapping("/update/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book newBook){

        System.out.println("UPDATE API HIT 🔥 ID: " + id);

        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // 🔥 Only these fields update honge
        book.setBookName(newBook.getBookName());
        book.setIssueDate(newBook.getIssueDate());
        book.setReturnDate(newBook.getReturnDate());

        bookRepo.save(book);

        System.out.println("UPDATED SUCCESS ✅");

        return "Updated Successfully";
    }

}
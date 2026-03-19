package com.example.book_service.controller;

import com.example.book_service.entity.Book;
import com.example.book_service.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book book){
        return service.addBook(book);
    }
    @GetMapping
    public List<Book>getBooks(){
        return service.getBooks();
    }
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,@RequestBody Book book){
        return service.updateBook(id,book);
    }
}

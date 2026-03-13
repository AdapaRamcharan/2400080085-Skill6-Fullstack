package com.klef.librarymvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klef.librarymvc.model.Book;

@RestController
public class LibraryController 
{

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome()
    {
        return "Welcome to Online Library System";
    }

    // 2 Count books
    @GetMapping("/count")
    public int countBooks()
    {
        return 500;
    }

    // 3 Book price
    @GetMapping("/price")
    public double bookPrice()
    {
        return 499.99;
    }

    // 4 List of book titles
    @GetMapping("/books")
    public List<String> books()
    {
        List<String> titles = new ArrayList<>();

        titles.add("Spring Boot Guide");
        titles.add("Java Programming");
        titles.add("Microservices Architecture");

        return titles;
    }

    // 5 Book details using PathVariable
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id)
    {
        return "Details of Book ID : " + id;
    }

    // 6 Search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title)
    {
        return "Searching for Book : " + title;
    }

    // 7 Author name
    @GetMapping("/author/{name}")
    public String authorName(@PathVariable String name)
    {
        return "Books written by Author : " + name;
    }

    // 8 Add book using POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book)
    {
        bookList.add(book);
        return "Book Added Successfully";
    }

    // 9 View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks()
    {
        return bookList;
    }

}
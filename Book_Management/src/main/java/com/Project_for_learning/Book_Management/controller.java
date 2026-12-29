package com.Project_for_learning.Book_Management;

import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class controller {
        @Autowired
        service serv;

    @GetMapping("/getbook{id}")
    ResponseEntity<BookDTO> getbook(@PathVariable int  id)
    {
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(serv.getbook(id));

    }
    @PostMapping("/addbook")
    public BookDTO addBook(@RequestBody @NonNull BookDTO book) {

        System.out.println("Author: " + book.getAuther());
        System.out.println("Book: " + book.getBook_name());
        System.out.println("Pages: " + book.getPages());
        System.out.println("Year: " + book.getYear());

        return serv.addbook(book);
    }
//    @DeleteMapping("/del{id}")
//    void del(@PathVariable  int id)
//    {
//        repo.deleteById(id);
//    }

}

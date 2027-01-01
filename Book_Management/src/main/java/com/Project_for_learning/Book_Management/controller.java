package com.Project_for_learning.Book_Management;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class controller {

    private final service serv;
    private final FirstProgramaticapproach firstProgramaticapproach;

    @Autowired
    public controller(service serv,
                      FirstProgramaticapproach firstProgramaticapproach) {
        this.serv = serv;
        this.firstProgramaticapproach = firstProgramaticapproach;
    }

    @GetMapping("/getbook/{id}")
    public ResponseEntity<BookDTO> getbook(@PathVariable int id) {
        return ResponseEntity.ok(serv.getbook(id));
    }

    @PostMapping("/addbook")
    @Transactional
    public BookDTO addBook(@RequestBody BookDTO book) {
        System.out.println("Before transaction");
        firstProgramaticapproach.update_use();
        System.out.println("After transaction");
        return serv.addbook(book);
    }
}
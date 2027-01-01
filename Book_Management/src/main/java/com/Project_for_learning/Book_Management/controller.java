package com.Project_for_learning.Book_Management;

import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@Log4j2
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
        log.info("This is and add book info");
        log.warn("This is and add book warning");
        log.error("This is and add book error");
        log.fatal("This is and add book fatal");
        log.trace("This is and add book trace");
        log.debug("This is and add book debug");
        return serv.addbook(book);
    }
}
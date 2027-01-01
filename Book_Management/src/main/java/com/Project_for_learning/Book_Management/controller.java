package com.Project_for_learning.Book_Management;

import jakarta.persistence.GeneratedValue;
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
//    @Transactional
    public ResponseEntity<BookDTO> getbook(@PathVariable int id)  {
        System.out.println("Before the execution");
        BookDTO b=serv.getbook(id);

        return ResponseEntity.ok(b);


//        return "SDSD";
    }

    @PostMapping("/addbook")
    @Transactional
    public BookDTO addBook(@RequestBody BookDTO book) throws Exception {
        System.out.println("Before transaction");
        firstProgramaticapproach.update_use();
        System.out.println("After transaction");
        return serv.addbook(book);
    }

    @DeleteMapping("/del/{id}")
    @Transactional
            public void deete(@PathVariable int id)
    {
        firstProgramaticapproach.update_use();
        serv.removebook(id);
    }
    @GetMapping("/hello")

    String data()
    {
        return "hello";
    }
}

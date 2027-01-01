package com.Project_for_learning.Book_Management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Service
public class service {
    @Autowired
    repository repo;
    @Transactional(propagation = Propagation.SUPPORTS)
    BookDTO getbook(int id) {

        try {
            String inc=new innerclassfunction().ifun(777);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return repo.getReferenceById(id);

    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    BookDTO addbook(BookDTO book) throws Exception {
//        throw new Exception();
        return repo.save(book);
    }

    @Transactional(propagation = Propagation.MANDATORY)
    void removebook(int id) {
        repo.deleteById(id);
    }

    void update(BookDTO book) {
        repo.saveAndFlush(book);
    }
}

class innerclassfunction
{
    @Transactional(propagation = Propagation.NESTED)
     String ifun(int  num) throws Exception {
        System.out.println("Inner function"+num);
        throw  new Exception();
    }
}
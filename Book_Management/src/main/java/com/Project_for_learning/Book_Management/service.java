package com.Project_for_learning.Book_Management;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class service {
    @Autowired
    repository repo;

    BookDTO getbook(int id) {
        return repo.getReferenceById(id);
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    BookDTO addbook(BookDTO book) {
        return repo.save(book);
    }

    void removebook(int id) {
        repo.deleteById(id);
    }

    void update(BookDTO book) {
        repo.saveAndFlush(book);
    }
}
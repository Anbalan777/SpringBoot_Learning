package com.Project_for_learning.Book_Management;

import jakarta.transaction.Transactional;
import jdk.jfr.Threshold;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionInterceptor;

import javax.management.relation.RoleUnresolved;

@Service

public class service {
    @Autowired
    repository repo;
    BookDTO getbook(int id)
    {
        return repo.getReferenceById(id);
    }
    @Transactional
    BookDTO addbook(BookDTO book)
    {

        return repo.save(book);
    }
    void removebook(int id)
    {
        repo.deleteById(id);
    }
    void update(BookDTO book)
    {
        repo.saveAndFlush(book);
    }

}

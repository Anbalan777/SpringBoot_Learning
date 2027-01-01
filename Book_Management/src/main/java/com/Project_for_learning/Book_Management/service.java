package com.Project_for_learning.Book_Management;

import lombok.extern.log4j.Log4j2;
import org.apache.juli.logging.LogFactory;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service

public class service {
    @Autowired
    repository repo;
    private final static Logger log= LoggerFactory.getLogger(service.class);
    BookDTO getbook(int id) {
        return repo.getReferenceById(id);
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    BookDTO addbook(BookDTO book) {

        log.info("manual This is and add book info");
        log.warn("This is and add book warning");
        log.error("This is and add book error");

        log.trace("This is and add book trace");
        log.debug("This is and add book debug");
        return repo.save(book);
    }

    void removebook(int id) {
        repo.deleteById(id);
    }

    void update(BookDTO book) {
        repo.saveAndFlush(book);
    }
}
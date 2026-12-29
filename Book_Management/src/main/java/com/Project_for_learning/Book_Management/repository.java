package com.Project_for_learning.Book_Management;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

@org.springframework.stereotype.Repository
public interface repository extends JpaRepository<BookDTO,Integer> {
}

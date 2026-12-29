package com.Project_for_learning.Book_Management;

import jakarta.persistence.GeneratedValue;

public class Entity {

    @GeneratedValue
    Integer id;
    String Book_name;
    int pages;
    String Auther;
    int year;

}

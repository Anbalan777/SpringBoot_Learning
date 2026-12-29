package com.Project_for_learning.Book_Management;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {
    @Id
    @GeneratedValue
    private Integer id;
    private String Book_name;
    private int pages;
    private String Auther;
    @Column(name = "Published_year")
    private  int year;


}

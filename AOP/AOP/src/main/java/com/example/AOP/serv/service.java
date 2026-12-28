package com.example.AOP.serv;

import org.springframework.stereotype.Service;

@Service
public class service {

    public String addfood()
    {
        System.out.println("add food function");
        return "Food added...|";
    }
    public String addfood1()
    {
        System.out.println("add food function");
        return "Food added...|";
    }
    String addfood2()
    {
        System.out.println("add food function");
        return "Food added...|";
    }
}

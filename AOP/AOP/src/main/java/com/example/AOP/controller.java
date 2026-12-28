package com.example.AOP;

import com.example.AOP.serv.filterfood;
import com.example.AOP.serv.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
@RequestMapping("/api")
public class controller {
    @Autowired
    service sr;
    @Autowired
    filterfood d;
    @GetMapping("/food")
    String afood()
    {
        sr.addfood();
        d.filterffo();

        return sr.addfood1();
    }
}

package com.example.AOP.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import javax.xml.crypto.Data;
import java.util.Date;

@Aspect
@Component
public class Loggingaspect {
//    @After("execution(* com.example.AOP.serv.service.addfood(..))")
//@After("execution(* com.example.AOP.serv.service.*")
//    public void log()
//    {
//        System.out.println("Aspect log called");
//    }
    @Before("execution(* com.example.AOP.serv.service.addfood(..))")
    public void log1()
    {
        System.out.println("Aspect log called before");
    }

//    @Around("execution(* com.example.AOP.*.*")
//    public void log1A()
//    {
//        System.out.println("Aspect log called"+ new Date().getTime());
//    }
    @Around("within(com.example.AOP.serv.service)")
    public Object log1A1(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("Aspect log called - Before");

        Object result = joinPoint.proceed();

//        System.out.println("Aspect log called - After"+new Date().getTime());

        return result;
    }

}

package com.example.module1;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component // i am telling to manage this class by the spring container 
//so all the object creation and various task are managed by the spring container 

public class paymentService {
    public void pay(){
        System.out.println("paying...");
    }
    @PostConstruct
    public void postConstruct(){
        System.out.println("Called after initalization");
    }
    @PreDestroy
    public void predestroy(){
        System.out.println("Called before destruction");
    
    }
    
}

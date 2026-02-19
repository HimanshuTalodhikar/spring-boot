package com.example.module1.impl;

import com.example.module1.NotificationService;

public class EmailService implements NotificationService {

    @Override
    public void send(String messsage) {
       System.out.println("sending the notification from email...");
    }
    
}

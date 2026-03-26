package com.example.demo.skill5;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 501;
    private String name = "Java Spring Certification";
    private String dateOfCompletion = "2026-03-25";

    public void display() {
        System.out.println("Certification ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Completed On: " + dateOfCompletion);
    }
}
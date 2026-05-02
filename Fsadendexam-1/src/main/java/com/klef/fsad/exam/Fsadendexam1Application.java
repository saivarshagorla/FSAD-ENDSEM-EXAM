package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;
import java.util.Date;

@SpringBootApplication
public class Fsadendexam1Application 
{
    @Autowired
    private TicketRepository repo;

    public static void main(String[] args) 
    {
        SpringApplication.run(Fsadendexam1Application.class, args);
    }

    @PostConstruct
    public void run() 
    {
        // INSERT
        Ticket t = new Ticket();
        t.setName("Movie Ticket");
        t.setStatus("Booked");
        t.setDate(new Date());

        repo.save(t);
        System.out.println("Inserted");

        // UPDATE using HQL
        int rows = repo.updateTicket("Concert Ticket", "Confirmed", t.getId());
        System.out.println("Updated Rows: " + rows);
    }
}
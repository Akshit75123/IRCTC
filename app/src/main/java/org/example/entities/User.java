package org.example.entities;

import java.util.List;

public class User {
    private String name;
    private String passWord;
    private String hashedPassword;
    private List<Ticket> ticketsBooked;
    private String userId;
}
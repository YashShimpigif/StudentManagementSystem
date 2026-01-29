package com.example.sms;

import javax.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int marks;

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setMarks(int marks) { this.marks = marks; }
}

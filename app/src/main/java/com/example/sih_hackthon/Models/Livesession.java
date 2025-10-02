package com.example.sih_hackthon.Models;


public class Livesession {
    private int id;
    private String course;
    private String title;
    private String instructor;
    private String date;
    private String time;
    private String status;

    public Livesession() {}

    public Livesession(int id, String course, String title, String instructor,
                       String date, String time, String status) {
        this.id = id;
        this.course = course;
        this.title = title;
        this.instructor = instructor;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

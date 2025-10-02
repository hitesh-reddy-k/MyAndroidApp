package com.example.sih_hackthon.Models;

public class assignment {
    private int id;
    private String course;
    private String title;
    private String dueDate;
    private String status;
    private String type;
    private int points;
    private String grade;

    public assignment() {
    }

    public assignment(int id, String course, String title, String dueDate,
                      String status, String type, int points) {
        this.id = id;
        this.course = course;
        this.title = title;
        this.dueDate = dueDate;
        this.status = status;
        this.type = type;
        this.points = points;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getCourse() {
        return course;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getStatus() {
        return status;
    }

    public String getType() {
        return type;
    }

    public int getPoints() {
        return points;
    }

    public String getGrade() {
        return grade;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
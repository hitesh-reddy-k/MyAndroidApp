package com.example.sih_hackthon.Models;

public class Student {
    private String name;
    private String rollNumber;
    private String program;
    private String joinDate;
    private int studyStreak;

    public Student() {}

    public Student(String name, String rollNumber, String program, String joinDate, int studyStreak) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.program = program;
        this.joinDate = joinDate;
        this.studyStreak = studyStreak;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getJoinDate() { return joinDate; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }

    public int getStudyStreak() { return studyStreak; }
    public void setStudyStreak(int studyStreak) { this.studyStreak = studyStreak; }
}
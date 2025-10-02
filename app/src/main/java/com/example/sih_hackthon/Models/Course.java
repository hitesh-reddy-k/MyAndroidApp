package com.example.sih_hackthon.Models;

public class Course {
    private int id;
    private String name;
    private String instructor;
    private String institution;
    private int progress;
    private String nextLecture;
    private int assignments;
    private String grade;
    private String description;

    public Course() {}

    public Course(int id, String name, String instructor, String institution,
                  int progress, String nextLecture, int assignments, String grade, String description) {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
        this.institution = institution;
        this.progress = progress;
        this.nextLecture = nextLecture;
        this.assignments = assignments;
        this.grade = grade;
        this.description = description;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getInstructor() { return instructor; }
    public String getInstitution() { return institution; }
    public int getProgress() { return progress; }
    public String getNextLecture() { return nextLecture; }
    public int getAssignments() { return assignments; }
    public String getGrade() { return grade; }
    public String getDescription() { return description; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public void setInstitution(String institution) { this.institution = institution; }
    public void setProgress(int progress) { this.progress = progress; }
    public void setNextLecture(String nextLecture) { this.nextLecture = nextLecture; }
    public void setAssignments(int assignments) { this.assignments = assignments; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setDescription(String description) { this.description = description; }
}
package com.example.sih_hackthon.Data;

import com.example.sih_hackthon.Models.Course;
import com.example.sih_hackthon.Models.assignment;
import com.example.sih_hackthon.Models.Livesession;
import com.example.sih_hackthon.Models.Student;

import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private Student student;
    private List<Course> courses;
    private List<assignment> assignments;
    private List<Livesession> liveSessions;

    private DataManager() {
        initializeData();
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    private void initializeData() {
        // Initialize student data
        student = new Student(
                "Arjun Patel",
                "EDU2024001",
                "Advanced AI/ML Certification",
                "August 2024",
                15
        );

        // Initialize courses data
        courses = new ArrayList<>();
        courses.add(new Course(
                1,
                "Machine Learning Fundamentals",
                "Prof. Amit Sharma",
                "IIT Bombay",
                75,
                "Oct 2, 2024 - 2:00 PM",
                2,
                "A",
                "Foundation concepts of ML algorithms and statistical learning"
        ));
        courses.add(new Course(
                2,
                "Deep Learning & Neural Networks",
                "Dr. Priya Gupta",
                "IIT Delhi",
                60,
                "Oct 3, 2024 - 10:00 AM",
                1,
                "A-",
                "Advanced neural network architectures and deep learning"
        ));
        courses.add(new Course(
                3,
                "Algorithm Design & Analysis",
                "Prof. Suresh Kumar",
                "IIT Madras",
                85,
                "Oct 4, 2024 - 4:00 PM",
                0,
                "A+",
                "Algorithmic problem solving and complexity analysis"
        ));
        courses.add(new Course(
                4,
                "Computer Vision",
                "Dr. Rahul Singh",
                "IIT Kharagpur",
                40,
                "Oct 5, 2024 - 11:00 AM",
                3,
                "B+",
                "Image processing, object detection, and vision algorithms"
        ));

        // Initialize assignments data
        assignments = new ArrayList<>();
        assignments.add(new assignment(
                1,
                "Machine Learning Fundamentals",
                "Linear Regression Implementation",
                "Oct 5, 2024",
                "pending",
                "coding",
                100
        ));
        assignments.add(new assignment(
                2,
                "Deep Learning & Neural Networks",
                "CNN Architecture Design",
                "Oct 7, 2024",
                "pending",
                "project",
                150
        ));
        assignments.add(new assignment(
                3,
                "Computer Vision",
                "Image Classification Project",
                "Oct 10, 2024",
                "pending",
                "project",
                200
        ));
        assignment submittedAssignment = new assignment(
                4,
                "Algorithm Design & Analysis",
                "Dynamic Programming Solutions",
                "Oct 1, 2024",
                "submitted",
                "coding",
                80
        );
        submittedAssignment.setGrade("95/100");
        assignments.add(submittedAssignment);

        // Initialize live sessions data
        liveSessions = new ArrayList<>();
        liveSessions.add(new Livesession(
                1,
                "Machine Learning Fundamentals",
                "Support Vector Machines",
                "Prof. Amit Sharma",
                "Oct 2, 2024",
                "2:00 PM - 3:30 PM",
                "upcoming"
        ));
        liveSessions.add(new Livesession(
                2,
                "Deep Learning & Neural Networks",
                "Recurrent Neural Networks",
                "Dr. Priya Gupta",
                "Oct 3, 2024",
                "10:00 AM - 11:30 AM",
                "upcoming"
        ));
    }

    // Getters
    public Student getStudent() { return student; }

    public List<Course> getCourses() { return courses; }

    public List<assignment> getAssignments() { return assignments; }

    public List<assignment> getPendingAssignments() {
        List<assignment> pending = new ArrayList<>();
        for (assignment assignment : assignments) {
            if ("pending".equals(assignment.getStatus())) {
                pending.add(assignment);
            }
        }
        return pending;
    }

    public List<assignment> getSubmittedAssignments() {
        List<assignment> submitted = new ArrayList<>();
        for (assignment assignment : assignments) {
            if ("submitted".equals(assignment.getStatus())) {
                submitted.add(assignment);
            }
        }
        return submitted;
    }

    public List<assignment> getGradedAssignments() {
        List<assignment> graded = new ArrayList<>();
        for (assignment assignment : assignments) {
            if ("submitted".equals(assignment.getStatus()) && assignment.getGrade() != null) {
                graded.add(assignment);
            }
        }
        return graded;
    }

    public List<Livesession> getLiveSessions() { return liveSessions; }

    public List<Livesession> getUpcomingSessions() {
        List<Livesession> upcoming = new ArrayList<>();
        for (Livesession session : liveSessions) {
            if ("upcoming".equals(session.getStatus())) {
                upcoming.add(session);
            }
        }
        return upcoming;
    }
}
package com.example.lab4;

public class Course {

    public String getCourseId() {
        return courseId;
    }

    String courseId;
    String courseName;

    public Course() {
    }

    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }
}

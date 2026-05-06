package com.example.lab4_ammar;

public class Course {
    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    String courseId;

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    String courseName;

    public Course() {}

}

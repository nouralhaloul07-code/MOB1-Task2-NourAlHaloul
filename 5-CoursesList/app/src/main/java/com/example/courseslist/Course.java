package com.example.courseslist;

public class Course {
    int imageResId;
    String name;
    int availableCourses;

    public Course(int imageResId, String name, int availableCourses) {
        this.imageResId = imageResId;
        this.name = name;
        this.availableCourses = availableCourses;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getName() {
        return name;
    }

    public int getAvailableCourses() {
        return availableCourses;
    }
}

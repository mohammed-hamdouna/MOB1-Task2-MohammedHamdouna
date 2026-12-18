package com.example.courseslistapp;

public class Course {
    private final String title;
    private final int count;
    private final int imageResId;

    public Course(String title, int count, int imageResId) {
        this.title = title;
        this.count = count;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public int getCount() {
        return count;
    }

    public int getImageResId() {
        return imageResId;
    }
}
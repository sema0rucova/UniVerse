// com/example/universe/model/Exam.java
package com.example.universe.ui.exam_schedule;

public class Exam {
    private String name;
    private String date;

    public Exam(String name, String date) {
        this.name = name;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }
}

package com.example.universe.ui.exam_schedule;

public class Exam implements Comparable<Exam> {
    private String name;
    private String date; // Örn: "2025-06-15"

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

    @Override
    public int compareTo(Exam other) {
        return this.date.compareTo(other.date); // String tarih sıralaması
    }
}

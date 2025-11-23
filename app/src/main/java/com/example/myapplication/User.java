package com.example.myapplication;

public class User {
    private long id;
    private String name;
    private int year;
    public User(long id, String name, int year) {
        this.id = id;
        this.name = name;
        this.year = year;
    }

    public User(String name, int year) {
        this.name = name;
        this.year = year;
    }

    public User() {}


    public long getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public String getName() {
        return name;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getFullInfo() {
        return String.format("#%s. %s %d", this.id, this.name, this.year);
    }
}

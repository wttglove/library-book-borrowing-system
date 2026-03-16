package com.library;

public class User {
    private int id;
    private String username;

    User(int id, String username) {
        this.id = id;
        this.username = username;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return username;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setName(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "Name: " + username;
    }
}

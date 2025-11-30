package com.myshop.model;

public class User {
    private String id;
    private String username;
    private String fullname;
    private String position;

    public User(String id, String username, String fullname, String position) {
        this.id = id;
        this.username = username;
        this.fullname = fullname;
        this.position = position;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getFullname() { return fullname; }
    public String getPosition() { return position; }

    @Override
    public String toString() {
        return fullname + " (" + username + ")";
    }
}

package com.example.dosecertaproject.Models;

public class User {
    private static int autoIncrementId = 1;
    public int id;
    public String username;
    public String email;
    public String password;


    public User(String username, String email, String password) {
        this.id = autoIncrementId;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

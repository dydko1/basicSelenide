package com.dydko.old.reflection.older1;

public class User {

    private String username;
    private String email;
    private int age;

    public User() {
        this.username = "anonymous";
        this.email = "unknown";
        this.age = 0;
    }
    
    public User(String username) {
        this.username = username;
    }

    private User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public User(String username, String email, int age) {
        this.username = username;
        this.email = email;
        this.age = age;
    }

    public void login() {
        System.out.println(username + " logged in");
    }

    public void logout() {
        System.out.println(username + " logged out");
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public void updateEmail(String newEmail) {
        this.email = newEmail;
    }

    public String getUserInfo(String prefix) {
        return prefix + ": " + username + " (" + email + ")";
    }

    private void resetPassword() {
        System.out.println("Password reset");
    }

    public static void printApplicationName() {
        System.out.println("QA Automation System");
    }
}
package com.example.app;

public class User {
    private String name;
    private String email;
    private int age;
    private boolean admin;
    private String phone;

    public User(String name, String email, int age, boolean admin, String phone) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.admin = admin;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public boolean isAdmin() {
        return admin;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "User{" +
            "name='" + name + '\'' +
            ", email='" + email + '\'' +
            ", age=" + age +
            ", admin=" + admin +
            ", phone='" + phone + '\'' +
            '}';
    }
}

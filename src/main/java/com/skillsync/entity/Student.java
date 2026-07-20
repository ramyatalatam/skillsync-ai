package com.skillsync.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String branch;

    private String college;

    private String year;

    private String phone;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(Long id, String branch, String college, String year, String phone, User user) {
        this.id = id;
        this.branch = branch;
        this.college = college;
        this.year = year;
        this.phone = phone;
        this.user = user;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
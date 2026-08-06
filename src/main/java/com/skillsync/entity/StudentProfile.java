package com.skillsync.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "student_profile")
public class StudentProfile {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(unique = true)
    private Long userId;


    private String collegeName;


    private String degree;


    private String branch;


    private String skills;


    private String githubLink;


    private String linkedinLink;


    private String resumeLink;



    // Default constructor
    public StudentProfile() {

    }



    // Getters and Setters

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Long getUserId() {
        return userId;
    }


    public void setUserId(Long userId) {
        this.userId = userId;
    }


    public String getCollegeName() {
        return collegeName;
    }


    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }


    public String getDegree() {
        return degree;
    }


    public void setDegree(String degree) {
        this.degree = degree;
    }


    public String getBranch() {
        return branch;
    }


    public void setBranch(String branch) {
        this.branch = branch;
    }


    public String getSkills() {
        return skills;
    }


    public void setSkills(String skills) {
        this.skills = skills;
    }


    public String getGithubLink() {
        return githubLink;
    }


    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
    }


    public String getLinkedinLink() {
        return linkedinLink;
    }


    public void setLinkedinLink(String linkedinLink) {
        this.linkedinLink = linkedinLink;
    }


    public String getResumeLink() {
        return resumeLink;
    }


    public void setResumeLink(String resumeLink) {
        this.resumeLink = resumeLink;
    }

}
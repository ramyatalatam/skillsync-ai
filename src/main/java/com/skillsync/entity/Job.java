package com.skillsync.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobTitle;

    private String description;

    private String location;

    private String salary;

    private String experience;

    private String skillsRequired;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    // Default Constructor
    public Job() {
    }

    // Parameterized Constructor
    public Job(Long id, String jobTitle, String description,
               String location, String salary,
               String experience, String skillsRequired,
               Company company) {

        this.id = id;
        this.jobTitle = jobTitle;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.experience = experience;
        this.skillsRequired = skillsRequired;
        this.company = company;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getSkillsRequired() {
        return skillsRequired;
    }

    public void setSkillsRequired(String skillsRequired) {
        this.skillsRequired = skillsRequired;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}
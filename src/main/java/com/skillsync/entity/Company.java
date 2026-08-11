package com.skillsync.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private String website;

    private String location;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Default Constructor
    public Company() {
    }

    // Getter
    public Long getId() {
        return id;
    }

    // Setter
    public void setId(Long id) {
        this.id = id;
    }

    // Getter
    public String getCompanyName() {
        return companyName;
    }

    // Setter
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    // Getter
    public String getWebsite() {
        return website;
    }

    // Setter
    public void setWebsite(String website) {
        this.website = website;
    }

    // Getter
    public String getLocation() {
        return location;
    }

    // Setter
    public void setLocation(String location) {
        this.location = location;
    }

    // Getter
    public User getUser() {
        return user;
    }

    // Setter
    public void setUser(User user) {
        this.user = user;
    }
}
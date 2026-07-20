package com.skillsync.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String skillName;

    private String skillLevel;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // Default Constructor
    public Skill() {
    }

    // Parameterized Constructor
    public Skill(Long id, String skillName, String skillLevel, Student student) {
        this.id = id;
        this.skillName = skillName;
        this.skillLevel = skillLevel;
        this.student = student;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
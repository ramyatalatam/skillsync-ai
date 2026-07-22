package com.skillsync.dto;

import java.util.List;

public class StudentDashboardResponse {

    private StudentProfileResponse profile;

    private List<SkillResponse> skills;

    private List<ProjectResponse> projects;

    private ResumeResponse resume;

    private List<SavedJobResponse> savedJobs;

    private List<JobApplicationResponse> appliedJobs;

    public StudentProfileResponse getProfile() {
        return profile;
    }

    public void setProfile(StudentProfileResponse profile) {
        this.profile = profile;
    }

    public List<SkillResponse> getSkills() {
        return skills;
    }

    public void setSkills(List<SkillResponse> skills) {
        this.skills = skills;
    }

    public List<ProjectResponse> getProjects() {
        return projects;
    }

    public void setProjects(List<ProjectResponse> projects) {
        this.projects = projects;
    }

    public ResumeResponse getResume() {
        return resume;
    }

    public void setResume(ResumeResponse resume) {
        this.resume = resume;
    }

    public List<SavedJobResponse> getSavedJobs() {
        return savedJobs;
    }

    public void setSavedJobs(List<SavedJobResponse> savedJobs) {
        this.savedJobs = savedJobs;
    }

    public List<JobApplicationResponse> getAppliedJobs() {
        return appliedJobs;
    }

    public void setAppliedJobs(List<JobApplicationResponse> appliedJobs) {
        this.appliedJobs = appliedJobs;
    }
}
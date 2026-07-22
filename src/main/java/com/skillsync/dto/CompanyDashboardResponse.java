package com.skillsync.dto;

import java.util.List;

public class CompanyDashboardResponse {

    private CompanyResponse company;

    private List<JobResponse> jobs;

    private List<JobApplicationResponse> applications;

    private int totalJobs;

    private int totalApplications;

    public CompanyResponse getCompany() {
        return company;
    }

    public void setCompany(CompanyResponse company) {
        this.company = company;
    }

    public List<JobResponse> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobResponse> jobs) {
        this.jobs = jobs;
    }

    public List<JobApplicationResponse> getApplications() {
        return applications;
    }

    public void setApplications(List<JobApplicationResponse> applications) {
        this.applications = applications;
    }

    public int getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(int totalJobs) {
        this.totalJobs = totalJobs;
    }

    public int getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(int totalApplications) {
        this.totalApplications = totalApplications;
    }
}

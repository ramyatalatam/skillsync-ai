package com.skillsync.controller;

import com.skillsync.dto.CompanyDashboardResponse;
import com.skillsync.service.CompanyDashboardService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company/dashboard")
public class CompanyDashboardController {

    private final CompanyDashboardService companyDashboardService;

    public CompanyDashboardController(
            CompanyDashboardService companyDashboardService) {

        this.companyDashboardService = companyDashboardService;
    }

    @GetMapping("/{companyId}")
    public CompanyDashboardResponse getDashboard(
            @PathVariable Long companyId) {

        return companyDashboardService.getDashboard(companyId);
    }
}
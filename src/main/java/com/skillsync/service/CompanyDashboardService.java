package com.skillsync.service;

import com.skillsync.dto.CompanyDashboardResponse;

public interface CompanyDashboardService {

    CompanyDashboardResponse getDashboard(Long companyId);

}
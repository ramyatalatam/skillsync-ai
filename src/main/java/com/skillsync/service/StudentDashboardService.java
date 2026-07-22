package com.skillsync.service;

import com.skillsync.dto.StudentDashboardResponse;

public interface StudentDashboardService {

    StudentDashboardResponse getDashboard(Long studentId);

}

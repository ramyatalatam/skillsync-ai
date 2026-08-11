package com.skillsync.service;

import com.skillsync.dto.CompanyRequest;
import com.skillsync.dto.CompanyResponse;

public interface CompanyService {

    // Register a new company
    CompanyResponse registerCompany(CompanyRequest request);

}
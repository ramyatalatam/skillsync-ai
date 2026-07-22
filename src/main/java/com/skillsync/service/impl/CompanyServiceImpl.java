package com.skillsync.service.impl;

import com.skillsync.dto.CompanyRequest;
import com.skillsync.dto.CompanyResponse;
import com.skillsync.entity.Company;
import com.skillsync.repository.CompanyRepository;
import com.skillsync.service.CompanyService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public CompanyServiceImpl(
            CompanyRepository companyRepository,
            PasswordEncoder passwordEncoder) {

        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public CompanyResponse registerCompany(CompanyRequest request) {

        Company company = new Company();

        company.setCompanyName(request.getCompanyName());
        company.setEmail(request.getEmail());
        company.setPassword(passwordEncoder.encode(request.getPassword()));
        company.setWebsite(request.getWebsite());
        company.setLocation(request.getLocation());

        Company saved = companyRepository.save(company);

        CompanyResponse response = new CompanyResponse();

        response.setId(saved.getId());
        response.setCompanyName(saved.getCompanyName());
        response.setEmail(saved.getEmail());
        response.setWebsite(saved.getWebsite());
        response.setLocation(saved.getLocation());

        return response;
    }
}
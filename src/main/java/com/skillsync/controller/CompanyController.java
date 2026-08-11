package com.skillsync.controller;

import com.skillsync.dto.CompanyRequest;
import com.skillsync.dto.CompanyResponse;
import com.skillsync.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company")
@CrossOrigin(origins = "http://localhost:5173")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    // Register Company
    @PostMapping("/register")
    public CompanyResponse registerCompany(
            @Valid @RequestBody CompanyRequest request) {

        return companyService.registerCompany(request);
    }

}
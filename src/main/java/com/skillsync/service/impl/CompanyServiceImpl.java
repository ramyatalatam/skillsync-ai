package com.skillsync.service.impl;


import com.skillsync.dto.CompanyRequest;
import com.skillsync.dto.CompanyResponse;

import com.skillsync.entity.Company;
import com.skillsync.entity.Role;
import com.skillsync.entity.User;

import com.skillsync.repository.CompanyRepository;
import com.skillsync.repository.RoleRepository;
import com.skillsync.repository.UserRepository;

import com.skillsync.service.CompanyService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class CompanyServiceImpl implements CompanyService {


    private final CompanyRepository companyRepository;

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;



    public CompanyServiceImpl(
            CompanyRepository companyRepository,
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {


        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;

    }




    @Override
    public CompanyResponse registerCompany(
            CompanyRequest request) {



        if(userRepository.findByEmail(request.getEmail()).isPresent()){

            throw new RuntimeException(
                    "Email already registered");

        }



        Role companyRole =
                roleRepository.findByName("COMPANY")
                .orElseThrow(() ->
                        new RuntimeException(
                                "COMPANY role not found"));





        // Create login user

        User user = new User();


        user.setFullName(
                request.getCompanyName());


        user.setEmail(
                request.getEmail());


        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));


        user.setRole(companyRole);



        User savedUser =
                userRepository.save(user);






        // Create company profile

        Company company = new Company();


        company.setCompanyName(
                request.getCompanyName());


        company.setWebsite(
                request.getWebsite());


        company.setLocation(
                request.getLocation());


        company.setUser(savedUser);



        Company savedCompany =
                companyRepository.save(company);






        CompanyResponse response =
                new CompanyResponse();


        response.setId(savedCompany.getId());

        response.setCompanyName(
                savedCompany.getCompanyName());


        response.setEmail(
                savedUser.getEmail());


        response.setWebsite(
                savedCompany.getWebsite());


        response.setLocation(
                savedCompany.getLocation());



        return response;

    }

}
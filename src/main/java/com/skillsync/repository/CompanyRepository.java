package com.skillsync.repository;

import com.skillsync.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // Find companies by location
    List<Company> findByLocationIgnoreCase(String location);

    // Find companies by company name
    List<Company> findByCompanyNameContainingIgnoreCase(String companyName);
}
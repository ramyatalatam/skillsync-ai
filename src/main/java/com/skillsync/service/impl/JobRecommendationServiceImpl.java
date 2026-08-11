package com.skillsync.service.impl;

import com.skillsync.dto.JobRecommendationResponse;
import com.skillsync.entity.Job;
import com.skillsync.entity.Skill;
import com.skillsync.repository.JobRepository;
import com.skillsync.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class JobRecommendationServiceImpl {

    private final SkillRepository skillRepository;
    private final JobRepository jobRepository;

    public JobRecommendationServiceImpl(SkillRepository skillRepository,
                                        JobRepository jobRepository) {
        this.skillRepository = skillRepository;
        this.jobRepository = jobRepository;
    }

    public List<JobRecommendationResponse> getRecommendedJobs(Long userId) {

        // 1. Fetch student's skills and build a lowercase set
        List<Skill> skills = skillRepository.findByUserId(userId);

        if (skills.isEmpty()) {
            return List.of();
        }

        Set<String> studentSkillSet = skills.stream()
                .map(s -> s.getSkillName().trim().toLowerCase())
                .collect(Collectors.toSet());

        // 2. Fetch all active jobs
        List<Job> activeJobs = jobRepository.findByActiveTrue();

        // 3. Score each job
        List<JobRecommendationResponse> recommendations = new ArrayList<>();

        for (Job job : activeJobs) {

            String rawRequired = job.getRequiredSkills();

            // Skip jobs with no required skills listed
            if (rawRequired == null || rawRequired.isBlank()) {
                continue;
            }

            // Tokenise the job's required skills
            String[] tokens = rawRequired.split(",");
            List<String> jobSkillTokens = new ArrayList<>();

            for (String token : tokens) {
                String trimmed = token.trim().toLowerCase();
                if (!trimmed.isEmpty()) {
                    jobSkillTokens.add(trimmed);
                }
            }

            if (jobSkillTokens.isEmpty()) {
                continue;
            }

            // 4. Compute intersection (matched skills)
            List<String> matched = jobSkillTokens.stream()
                    .filter(studentSkillSet::contains)
                    .collect(Collectors.toList());

            if (matched.isEmpty()) {
                continue; // exclude zero-match jobs
            }

            // 5. Calculate match percentage, rounded to 2 decimal places
            double raw = ((double) matched.size() / jobSkillTokens.size()) * 100.0;
            double matchPercent = BigDecimal.valueOf(raw)
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();

            // 6. Build response object
            JobRecommendationResponse response = new JobRecommendationResponse();
            response.setJobId(job.getId());
            response.setTitle(job.getTitle());
            response.setCompanyId(job.getCompany() != null ? job.getCompany().getId() : null);
            response.setLocation(job.getLocation());
            response.setSalary(job.getSalary());
            response.setJobType(job.getJobType());
            response.setRequiredSkills(job.getRequiredSkills());
            response.setMatchPercent(matchPercent);
            response.setMatchedSkills(matched);

            recommendations.add(response);
        }

        // 7. Sort by matchPercent descending
        recommendations.sort((a, b) -> Double.compare(b.getMatchPercent(), a.getMatchPercent()));

        return recommendations;
    }
}

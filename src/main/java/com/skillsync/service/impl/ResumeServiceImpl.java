package com.skillsync.service.impl;

import com.skillsync.entity.Resume;
import com.skillsync.repository.ResumeRepository;
import com.skillsync.service.ResumeService;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    // Folder where uploaded resumes will actually be stored
    private final Path uploadDirectory = Paths.get("uploads/resumes");

    public ResumeServiceImpl(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @Override
    public String uploadResume(Long userId, MultipartFile file) {

        // 1. Check whether a file was provided
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Resume file is required");
        }

        // 2. Allow only PDF files
        String contentType = file.getContentType();

        if (!"application/pdf".equalsIgnoreCase(contentType)) {
            throw new RuntimeException("Only PDF files are allowed");
        }

        // 3. Limit file size to 5 MB
        long maxFileSize = 5 * 1024 * 1024;

        if (file.getSize() > maxFileSize) {
            throw new RuntimeException("Resume size must be less than 5 MB");
        }

        try {

            // 4. Create uploads/resumes folder if it doesn't exist
            Files.createDirectories(uploadDirectory);

            // 5. Get original filename
            String originalFileName = file.getOriginalFilename();

            // 6. Generate unique filename
            String uniqueFileName =
                    UUID.randomUUID() + "_" + originalFileName;

            // 7. Create the complete file path
            Path filePath = uploadDirectory.resolve(uniqueFileName);

            // 8. Actually save the uploaded PDF
            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // 9. Save file information in database
            Resume resume = new Resume();

            resume.setUserId(userId);
            resume.setFileName(originalFileName);
            resume.setFilePath(filePath.toString());

            resumeRepository.save(resume);

            return "Resume uploaded successfully";

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to store resume: " + e.getMessage()
            );
        }
    }

    @Override
    public Resource downloadResume(Long userId) {
        Resume resume = resumeRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("No resume found for user " + userId));

        try {
            Path filePath = Paths.get(resume.getFilePath());
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                throw new RuntimeException("Resume file not found or not readable");
            }

            return resource;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Could not read resume file: " + e.getMessage());
        }
    }
}
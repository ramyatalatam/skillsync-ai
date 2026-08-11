package com.skillsync.controller;

import com.skillsync.service.ResumeService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins="http://localhost:5173")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService){
        this.resumeService = resumeService;
    }

    @PostMapping("/upload")
    public String uploadResume(
            @RequestParam Long userId,
            @RequestParam MultipartFile file){

        return resumeService.uploadResume(userId,file);
    }

    @GetMapping("/download")
    public ResponseEntity<Resource> downloadResume(@RequestParam Long userId) {
        Resource resource = resumeService.downloadResume(userId);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

}
package com.skillsync.controller;

import com.skillsync.service.ResumeService;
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

}
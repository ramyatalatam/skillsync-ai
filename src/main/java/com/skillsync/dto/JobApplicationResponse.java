package com.skillsync.dto;

import lombok.Data;

@Data
public class JobApplicationResponse {

    private Long id;

    private Long studentId;

    private Long jobId;

    private String applicationStatus;
}
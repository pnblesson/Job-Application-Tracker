package com.blesson.jobtracker.dto;

import com.blesson.jobtracker.model.ApplicationStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * What the client sends when creating or updating a job application.
 * Kept separate from the JobApplication entity so the API contract doesn't
 * accidentally change every time the database schema does.
 */
@Getter
@Setter
public class JobApplicationRequest {

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Job role/title is required")
    private String jobRole;

    private ApplicationStatus status;

    private LocalDate appliedDate;

    private String location;

    private String workMode;

    private String jobPostingUrl;

    private String notes;

    private Double salaryOffered;
}

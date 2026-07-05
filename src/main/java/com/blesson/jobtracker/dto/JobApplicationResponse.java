package com.blesson.jobtracker.dto;

import com.blesson.jobtracker.model.ApplicationStatus;
import com.blesson.jobtracker.model.JobApplication;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class JobApplicationResponse {
    private Long id;
    private String companyName;
    private String jobRole;
    private ApplicationStatus status;
    private LocalDate appliedDate;
    private String location;
    private String workMode;
    private String jobPostingUrl;
    private String notes;
    private Double salaryOffered;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /** Maps an entity to its response DTO. Keeps this logic in one place. */
    public static JobApplicationResponse fromEntity(JobApplication app) {
        return new JobApplicationResponse(
                app.getId(),
                app.getCompanyName(),
                app.getJobRole(),
                app.getStatus(),
                app.getAppliedDate(),
                app.getLocation(),
                app.getWorkMode(),
                app.getJobPostingUrl(),
                app.getNotes(),
                app.getSalaryOffered(),
                app.getCreatedAt(),
                app.getUpdatedAt()
        );
    }
}

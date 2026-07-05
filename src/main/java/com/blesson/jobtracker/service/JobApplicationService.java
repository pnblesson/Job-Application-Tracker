package com.blesson.jobtracker.service;

import com.blesson.jobtracker.dto.ApplicationStatsResponse;
import com.blesson.jobtracker.dto.JobApplicationRequest;
import com.blesson.jobtracker.exception.ResourceNotFoundException;
import com.blesson.jobtracker.model.ApplicationStatus;
import com.blesson.jobtracker.model.JobApplication;
import com.blesson.jobtracker.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * All business logic lives here, not in the controller. The controller's
 * only job is to translate HTTP <-> Java method calls; this class is where
 * you'd add rules like "can't mark WITHDRAWN as OFFER" later on.
 */
@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public List<JobApplication> getAll() {
        return repository.findAllByOrderByAppliedDateDesc();
    }

    public JobApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job application not found with id: " + id));
    }

    public List<JobApplication> getByStatus(ApplicationStatus status) {
        return repository.findByStatus(status);
    }

    public List<JobApplication> searchByCompany(String companyName) {
        return repository.findByCompanyNameContainingIgnoreCase(companyName);
    }

    public JobApplication create(JobApplicationRequest request) {
        JobApplication app = new JobApplication();
        applyRequestToEntity(request, app);
        return repository.save(app);
    }

    public JobApplication update(Long id, JobApplicationRequest request) {
        JobApplication existing = getById(id);
        applyRequestToEntity(request, existing);
        return repository.save(existing);
    }

    public void delete(Long id) {
        JobApplication existing = getById(id);
        repository.delete(existing);
    }

    public ApplicationStatsResponse getStats() {
        long total = repository.count();
        Map<String, Long> byStatus = new HashMap<>();
        for (ApplicationStatus status : ApplicationStatus.values()) {
            byStatus.put(status.name(), repository.countByStatus(status));
        }
        return new ApplicationStatsResponse(total, byStatus);
    }

    private void applyRequestToEntity(JobApplicationRequest request, JobApplication app) {
        app.setCompanyName(request.getCompanyName());
        app.setJobRole(request.getJobRole());
        app.setStatus(request.getStatus() != null ? request.getStatus() : ApplicationStatus.APPLIED);
        app.setAppliedDate(request.getAppliedDate());
        app.setLocation(request.getLocation());
        app.setWorkMode(request.getWorkMode());
        app.setJobPostingUrl(request.getJobPostingUrl());
        app.setNotes(request.getNotes());
        app.setSalaryOffered(request.getSalaryOffered());
    }
}

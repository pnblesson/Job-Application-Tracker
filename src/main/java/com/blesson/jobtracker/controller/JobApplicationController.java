package com.blesson.jobtracker.controller;

import com.blesson.jobtracker.dto.ApplicationStatsResponse;
import com.blesson.jobtracker.dto.JobApplicationRequest;
import com.blesson.jobtracker.dto.JobApplicationResponse;
import com.blesson.jobtracker.model.ApplicationStatus;
import com.blesson.jobtracker.model.JobApplication;
import com.blesson.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST API for job applications. Every endpoint returns JSON.
 * Base path: /api/applications
 */
@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
// ^ Allows the React dev server (CRA on 3000, Vite on 5173) to call this API
//   during local development. Tighten this to your real frontend domain
//   before deploying anywhere public.
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<JobApplicationResponse> getAll() {
        return toResponseList(service.getAll());
    }

    @GetMapping("/{id}")
    public JobApplicationResponse getById(@PathVariable Long id) {
        return JobApplicationResponse.fromEntity(service.getById(id));
    }

    @GetMapping("/status/{status}")
    public List<JobApplicationResponse> getByStatus(@PathVariable ApplicationStatus status) {
        return toResponseList(service.getByStatus(status));
    }

    @GetMapping("/search")
    public List<JobApplicationResponse> search(@RequestParam String company) {
        return toResponseList(service.searchByCompany(company));
    }

    @GetMapping("/stats")
    public ApplicationStatsResponse getStats() {
        return service.getStats();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplicationResponse create(@Valid @RequestBody JobApplicationRequest request) {
        return JobApplicationResponse.fromEntity(service.create(request));
    }

    @PutMapping("/{id}")
    public JobApplicationResponse update(@PathVariable Long id, @Valid @RequestBody JobApplicationRequest request) {
        return JobApplicationResponse.fromEntity(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    private List<JobApplicationResponse> toResponseList(List<JobApplication> apps) {
        return apps.stream().map(JobApplicationResponse::fromEntity).collect(Collectors.toList());
    }
}

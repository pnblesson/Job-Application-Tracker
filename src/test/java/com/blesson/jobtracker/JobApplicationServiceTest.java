package com.blesson.jobtracker;

import com.blesson.jobtracker.dto.JobApplicationRequest;
import com.blesson.jobtracker.exception.ResourceNotFoundException;
import com.blesson.jobtracker.model.ApplicationStatus;
import com.blesson.jobtracker.model.JobApplication;
import com.blesson.jobtracker.repository.JobApplicationRepository;
import com.blesson.jobtracker.service.JobApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for JobApplicationService. Uses Mockito to fake the repository,
 * so these tests run in milliseconds and never touch a real database -
 * exactly the kind of test you'd want fast feedback from while developing.
 */
@ExtendWith(MockitoExtension.class)
class JobApplicationServiceTest {

    @Mock
    private JobApplicationRepository repository;

    @InjectMocks
    private JobApplicationService service;

    private JobApplication sampleApp;

    @BeforeEach
    void setUp() {
        sampleApp = new JobApplication();
        sampleApp.setId(1L);
        sampleApp.setCompanyName("Google");
        sampleApp.setJobRole("Software Engineer");
        sampleApp.setStatus(ApplicationStatus.APPLIED);
    }

    @Test
    void getById_returnsApplication_whenExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleApp));

        JobApplication result = service.getById(1L);

        assertEquals("Google", result.getCompanyName());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void getById_throwsException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }

    @Test
    void create_savesNewApplication_withDefaultStatus() {
        JobApplicationRequest request = new JobApplicationRequest();
        request.setCompanyName("Microsoft");
        request.setJobRole("Backend Developer");
        // status intentionally left null - should default to APPLIED

        when(repository.save(any(JobApplication.class))).thenAnswer(inv -> inv.getArgument(0));

        JobApplication result = service.create(request);

        assertEquals("Microsoft", result.getCompanyName());
        assertEquals(ApplicationStatus.APPLIED, result.getStatus());
    }

    @Test
    void update_changesFields_onExistingApplication() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleApp));
        when(repository.save(any(JobApplication.class))).thenAnswer(inv -> inv.getArgument(0));

        JobApplicationRequest request = new JobApplicationRequest();
        request.setCompanyName("Google");
        request.setJobRole("Senior Software Engineer");
        request.setStatus(ApplicationStatus.INTERVIEW);

        JobApplication result = service.update(1L, request);

        assertEquals(ApplicationStatus.INTERVIEW, result.getStatus());
        assertEquals("Senior Software Engineer", result.getJobRole());
    }

    @Test
    void delete_removesApplication_whenExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleApp));

        service.delete(1L);

        verify(repository, times(1)).delete(sampleApp);
    }

    @Test
    void getByStatus_returnsFilteredList() {
        when(repository.findByStatus(ApplicationStatus.OFFER)).thenReturn(List.of(sampleApp));

        List<JobApplication> results = service.getByStatus(ApplicationStatus.OFFER);

        assertEquals(1, results.size());
    }
}

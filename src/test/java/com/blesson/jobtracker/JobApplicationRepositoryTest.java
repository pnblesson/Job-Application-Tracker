package com.blesson.jobtracker;

import com.blesson.jobtracker.model.ApplicationStatus;
import com.blesson.jobtracker.model.JobApplication;
import com.blesson.jobtracker.repository.JobApplicationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @DataJpaTest spins up an in-memory H2 database (see application-test.properties)
 * and only loads the JPA-related parts of Spring, so this runs much faster
 * than a full @SpringBootTest. Good for verifying custom query methods
 * actually do what their names promise.
 */
@DataJpaTest
@ActiveProfiles("test")
class JobApplicationRepositoryTest {

    @Autowired
    private JobApplicationRepository repository;

    @Test
    void findByStatus_returnsOnlyMatchingApplications() {
        saveApp("Google", "SWE Intern", ApplicationStatus.APPLIED);
        saveApp("Amazon", "SDE-1", ApplicationStatus.INTERVIEW);
        saveApp("Microsoft", "SWE", ApplicationStatus.INTERVIEW);

        List<JobApplication> interviewing = repository.findByStatus(ApplicationStatus.INTERVIEW);

        assertEquals(2, interviewing.size());
    }

    @Test
    void findByCompanyNameContainingIgnoreCase_isCaseInsensitive() {
        saveApp("Google", "SWE Intern", ApplicationStatus.APPLIED);

        List<JobApplication> results = repository.findByCompanyNameContainingIgnoreCase("google");

        assertEquals(1, results.size());
        assertEquals("Google", results.get(0).getCompanyName());
    }

    @Test
    void countByStatus_countsCorrectly() {
        saveApp("Google", "SWE", ApplicationStatus.OFFER);
        saveApp("Amazon", "SDE", ApplicationStatus.OFFER);
        saveApp("Meta", "SWE", ApplicationStatus.REJECTED);

        assertEquals(2, repository.countByStatus(ApplicationStatus.OFFER));
        assertEquals(1, repository.countByStatus(ApplicationStatus.REJECTED));
    }

    private void saveApp(String company, String role, ApplicationStatus status) {
        JobApplication app = new JobApplication();
        app.setCompanyName(company);
        app.setJobRole(role);
        app.setStatus(status);
        app.setAppliedDate(LocalDate.now());
        repository.save(app);
    }
}

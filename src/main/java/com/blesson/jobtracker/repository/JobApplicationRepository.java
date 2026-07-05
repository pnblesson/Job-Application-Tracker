package com.blesson.jobtracker.repository;

import com.blesson.jobtracker.model.ApplicationStatus;
import com.blesson.jobtracker.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA generates the implementation of this interface at runtime -
 * no SQL to write for basic CRUD. The extra finder methods below follow
 * Spring's method-name query convention: Spring parses the method name and
 * builds the query automatically (findByStatus -> WHERE status = ?).
 */
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStatus(ApplicationStatus status);

    List<JobApplication> findByCompanyNameContainingIgnoreCase(String companyName);

    List<JobApplication> findAllByOrderByAppliedDateDesc();

    long countByStatus(ApplicationStatus status);
}

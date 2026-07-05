package com.blesson.jobtracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Job Application Tracker backend.
 * Run with: mvn spring-boot:run
 */
@SpringBootApplication
public class JobApplicationTrackerApplication {
    public static void main(String[] args) {
        SpringApplication.run(JobApplicationTrackerApplication.class, args);
    }
}

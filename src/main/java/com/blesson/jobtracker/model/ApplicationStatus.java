package com.blesson.jobtracker.model;

/**
 * The stages a job application moves through. Kept as an enum (not a free
 * text field) so the database can never end up with inconsistent values
 * like "Interviewing" vs "interview" vs "Interview Round 1".
 */
public enum ApplicationStatus {
    WISHLIST,       // planning to apply
    APPLIED,
    ONLINE_ASSESSMENT,
    INTERVIEW,
    OFFER,
    REJECTED,
    WITHDRAWN
}

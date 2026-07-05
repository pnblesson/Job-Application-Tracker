package com.blesson.jobtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

/**
 * Summary counts for a dashboard view, e.g.:
 * { totalApplications: 12, byStatus: { APPLIED: 5, INTERVIEW: 3, OFFER: 1, ... } }
 */
@Getter
@AllArgsConstructor
public class ApplicationStatsResponse {
    private long totalApplications;
    private Map<String, Long> byStatus;
}

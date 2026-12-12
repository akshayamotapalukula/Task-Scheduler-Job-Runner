package com.scheduler.service;

import com.scheduler.repository.JobRepository;
import com.scheduler.repository.JobExecutionRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardMonitoringService {

    private final JobRepository jobRepository;
    private final JobExecutionRepository executionRepository;

    public DashboardMonitoringService(
            JobRepository jobRepository,
            JobExecutionRepository executionRepository) {
        this.jobRepository = jobRepository;
        this.executionRepository = executionRepository;
    }

    public long getTotalJobs() {
        return jobRepository.count();
    }

    public long getActiveJobs() {
        return jobRepository.countByStatus("ACTIVE");
    }

    public long getDisabledJobs() {
        return jobRepository.countByEnabled(false);
    }

    public long getTotalExecutions() {
        return executionRepository.count();
    }

    public long getSuccessfulExecutions() {
        return executionRepository.countByStatus("SUCCESS");
    }

    public long getFailedExecutions() {
        return executionRepository.countByStatus("FAILED");
    }
}
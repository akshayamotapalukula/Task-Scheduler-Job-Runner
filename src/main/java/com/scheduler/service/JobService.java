
package com.scheduler.service;

import com.scheduler.model.Job;
import com.scheduler.repository.JobRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final JobSchedulerService jobSchedulerService;

    public JobService(
            JobRepository jobRepository,
            JobSchedulerService jobSchedulerService) {

        this.jobRepository = jobRepository;
        this.jobSchedulerService = jobSchedulerService;
    }

    // Create new job
    public Job createJob(Job job) {

        Job savedJob = jobRepository.save(job);

        scheduleIfActive(savedJob);

        return savedJob;
    }

    // Get all jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Get job by ID
    public Job getJobById(Long id) {

        return jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    // Update existing job
    public Job updateJob(Long id, Job updatedJob) {

        Job job = getJobById(id);

        job.setJobName(updatedJob.getJobName());
        job.setDescription(updatedJob.getDescription());
        job.setJobType(updatedJob.getJobType());
        job.setCronExpression(updatedJob.getCronExpression());
        job.setCommand(updatedJob.getCommand());

        // Update enabled status
        job.setEnabled(updatedJob.isEnabled());

        // Update status
        job.setStatus(updatedJob.getStatus());

        Job savedJob = jobRepository.save(job);

        scheduleIfActive(savedJob);

        return savedJob;
    }

    // Delete job
    public void deleteJob(Long id) {

        jobSchedulerService.deleteScheduledJob(id);

        jobRepository.deleteById(id);
    }

    // Search jobs
    public List<Job> searchJobs(String keyword) {
        return jobRepository.findByJobNameContainingIgnoreCase(keyword);
    }

    // Schedule or unschedule job
    private void scheduleIfActive(Job job) {

        if ("ACTIVE".equalsIgnoreCase(job.getStatus())
                && job.isEnabled()
                && job.getCronExpression() != null
                && !job.getCronExpression().isBlank()) {

            jobSchedulerService.scheduleJob(
                    job.getId(),
                    job.getCronExpression()
            );

        } else {

            jobSchedulerService.deleteScheduledJob(job.getId());
        }
    }
}


package com.scheduler.service;

import com.scheduler.model.Job;
import com.scheduler.model.JobExecution;
import com.scheduler.model.JobLog;

import com.scheduler.repository.JobRepository;
import com.scheduler.repository.JobExecutionRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JobExecutionService {

    private final JobExecutionRepository executionRepository;
    private final JobRepository jobRepository;
    private final TaskRunner taskRunner;
    private final JobLogService jobLogService;

    // Constructor
    public JobExecutionService(
            JobExecutionRepository executionRepository,
            JobRepository jobRepository,
            TaskRunner taskRunner,
            JobLogService jobLogService) {

        this.executionRepository = executionRepository;
        this.jobRepository = jobRepository;
        this.taskRunner = taskRunner;
        this.jobLogService = jobLogService;
    }

    // Execute job manually
    public JobExecution executeJob(Long jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                    new RuntimeException("Job not found"));

        JobExecution execution = new JobExecution();

        execution.setJob(job);
        execution.setStartTime(LocalDateTime.now());
        execution.setStatus("RUNNING");

        execution = executionRepository.save(execution);

        try {

            String result = taskRunner.execute(job.getCommand());

            execution.setOutput(result);
            execution.setStatus("SUCCESS");

            // Save success log
            JobLog log = new JobLog();
            log.setExecution(execution);
            log.setLogLevel("INFO");
            log.setMessage("Job executed successfully: " + result);

            jobLogService.saveLog(log);

        } catch (Exception e) {

            execution.setStatus("FAILED");
            execution.setErrorMessage(e.getMessage());

            // Save failure log
            JobLog log = new JobLog();
            log.setExecution(execution);
            log.setLogLevel("ERROR");
            log.setMessage("Job execution failed: " + e.getMessage());

            jobLogService.saveLog(log);
        }

        execution.setEndTime(LocalDateTime.now());

        return executionRepository.save(execution);
    }

    // Save execution
    public JobExecution saveExecution(JobExecution execution) {
        return executionRepository.save(execution);
    }

    // Get all executions
    public List<JobExecution> getAllExecutions() {
        return executionRepository.findAll();
    }

    // Get execution by ID
    public JobExecution getExecutionById(Long id) {
        return executionRepository.findById(id).orElse(null);
    }

    // Get executions by job ID
    public List<JobExecution> getExecutionsByJob(Long jobId) {
        return executionRepository.findByJobId(jobId);
    }
}


package com.scheduler.service;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.stereotype.Component;

@Component
public class ScheduledJob implements Job {

    private final JobExecutionService jobExecutionService;

    public ScheduledJob(JobExecutionService jobExecutionService) {
        this.jobExecutionService = jobExecutionService;
    }

    @Override
    public void execute(JobExecutionContext context)
            throws JobExecutionException {

        Long jobId = context.getMergedJobDataMap().getLong("jobId");

        try {
            jobExecutionService.executeJob(jobId);
        } catch (Exception e) {
            throw new JobExecutionException(
                    "Scheduled job failed: " + e.getMessage(), e);
        }
    }
}

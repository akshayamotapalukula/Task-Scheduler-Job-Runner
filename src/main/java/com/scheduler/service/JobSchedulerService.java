
package com.scheduler.service;

import org.quartz.CronExpression;
import org.quartz.CronScheduleBuilder;
import org.quartz.CronTrigger;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.springframework.stereotype.Service;

import java.util.TimeZone;

@Service
public class JobSchedulerService {

    private final Scheduler scheduler;

    public JobSchedulerService(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    // Validate cron expression
    public boolean validateCronExpression(String cronExpression) {
        return CronExpression.isValidExpression(cronExpression);
    }

    // Schedule a job
    public void scheduleJob(Long jobId, String cronExpression) {

        try {
            if (!validateCronExpression(cronExpression)) {
                throw new IllegalArgumentException(
                    "Invalid cron expression: " + cronExpression
                );
            }

            JobKey jobKey = JobKey.jobKey("job-" + jobId);
            TriggerKey triggerKey = TriggerKey.triggerKey("trigger-" + jobId);

            if (scheduler.checkExists(jobKey)) {
                scheduler.deleteJob(jobKey);
            }

            JobDetail jobDetail = JobBuilder.newJob(ScheduledJob.class)
                    .withIdentity(jobKey)
                    .usingJobData("jobId", jobId)
                    .build();

            CronTrigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity(triggerKey)
                    .withSchedule(
                        CronScheduleBuilder.cronSchedule(cronExpression)
                            .inTimeZone(TimeZone.getTimeZone("Asia/Kolkata"))
                    )
                    .build();

            scheduler.scheduleJob(jobDetail, trigger);

        } catch (Exception e) {
            throw new RuntimeException(
                "Unable to schedule job: " + e.getMessage(), e
            );
        }
    }

    // Delete scheduled job
    public void deleteScheduledJob(Long jobId) {

        try {
            JobKey jobKey = JobKey.jobKey("job-" + jobId);
            scheduler.deleteJob(jobKey);

        } catch (Exception e) {
            throw new RuntimeException(
                "Unable to delete scheduled job: " + e.getMessage(), e
            );
        }
    }
}

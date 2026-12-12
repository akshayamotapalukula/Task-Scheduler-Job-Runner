
package com.scheduler.service;

import com.scheduler.model.Job;
import com.scheduler.repository.JobRepository;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class JobSchedulerStartup implements ApplicationRunner {

    private final JobRepository jobRepository;
    private final JobSchedulerService jobSchedulerService;

    public JobSchedulerStartup(
            JobRepository jobRepository,
            JobSchedulerService jobSchedulerService) {

        this.jobRepository = jobRepository;
        this.jobSchedulerService = jobSchedulerService;
    }

    @Override
    public void run(ApplicationArguments args) {

        for (Job job : jobRepository.findAll()) {

            if ("ACTIVE".equalsIgnoreCase(job.getStatus())
                    && job.isEnabled()
                    && job.getCronExpression() != null
                    && !job.getCronExpression().isBlank()) {

                jobSchedulerService.scheduleJob(
                        job.getId(),
                        job.getCronExpression()
                );
            }
        }
    }
}

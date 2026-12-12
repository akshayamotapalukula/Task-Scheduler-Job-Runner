
package com.scheduler.service;

import com.scheduler.model.JobLog;
import com.scheduler.repository.JobLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobLogService {

    private final JobLogRepository jobLogRepository;

    public JobLogService(JobLogRepository jobLogRepository) {
        this.jobLogRepository = jobLogRepository;
    }

    public JobLog saveLog(JobLog log) {
        return jobLogRepository.save(log);
    }

    public List<JobLog> getAllLogs() {
        return jobLogRepository.findAll();
    }

    public List<JobLog> getLogsByExecution(Long executionId) {
        return jobLogRepository.findByExecutionId(executionId);
    }
}

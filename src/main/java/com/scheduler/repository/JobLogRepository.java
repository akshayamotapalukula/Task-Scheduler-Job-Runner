
package com.scheduler.repository;

import com.scheduler.model.JobLog;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface JobLogRepository extends JpaRepository<JobLog, Long> {

    List<JobLog> findByExecutionId(Long executionId);

    List<JobLog> findByLogLevel(String logLevel);
}

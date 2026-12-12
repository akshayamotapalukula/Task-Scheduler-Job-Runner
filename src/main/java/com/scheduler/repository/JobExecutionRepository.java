
package com.scheduler.repository;

import com.scheduler.model.JobExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobExecutionRepository extends JpaRepository<JobExecution, Long> {

    // Find executions by Job ID
    List<JobExecution> findByJobId(Long jobId);

    // Find executions by status
    List<JobExecution> findByStatus(String status);

    // Count executions by status
    long countByStatus(String status);
}

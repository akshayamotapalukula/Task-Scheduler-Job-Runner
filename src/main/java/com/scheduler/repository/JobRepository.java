
package com.scheduler.repository;

import com.scheduler.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // Search jobs by name
    List<Job> findByJobNameContainingIgnoreCase(String keyword);

    // Find jobs by status
    List<Job> findByStatus(String status);

    // Find jobs by enabled status
    List<Job> findByEnabled(boolean enabled);

    // Count jobs by status
    long countByStatus(String status);

    // Count jobs by enabled status
    long countByEnabled(boolean enabled);
}


package com.scheduler.controller;

import com.scheduler.model.Job;
import com.scheduler.service.JobService;
import com.scheduler.service.JobExecutionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;
    private final JobExecutionService jobExecutionService;

    // Constructor
    public JobController(
            JobService jobService,
            JobExecutionService jobExecutionService) {

        this.jobService = jobService;
        this.jobExecutionService = jobExecutionService;
    }

    // Display all jobs
    @GetMapping
    public String listJobs(Model model) {
        model.addAttribute("jobs", jobService.getAllJobs());
        return "jobs/list";
    }

    // Show create job page
    @GetMapping("/create")
    public String createJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "jobs/create";
    }

    // Save new job
    @PostMapping("/save")
    public String saveJob(@ModelAttribute Job job) {
        jobService.createJob(job);
        return "redirect:/jobs";
    }

    // View job details
    @GetMapping("/detail/{id}")
    public String viewJob(@PathVariable Long id, Model model) {
        model.addAttribute("job", jobService.getJobById(id));
        return "jobs/detail";
    }

    // Show edit page
    @GetMapping("/edit/{id}")
    public String editJobForm(@PathVariable Long id, Model model) {
        model.addAttribute("job", jobService.getJobById(id));
        return "jobs/edit";
    }

    // Update job
    @PostMapping("/update/{id}")
    public String updateJob(
            @PathVariable Long id,
            @ModelAttribute Job job) {

        jobService.updateJob(id, job);
        return "redirect:/jobs";
    }

    // Delete job
    @PostMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "redirect:/jobs";
    }

    // Search jobs
    @GetMapping("/search")
    public String searchJobs(
            @RequestParam String keyword,
            Model model) {

        model.addAttribute("jobs", jobService.searchJobs(keyword));
        model.addAttribute("keyword", keyword);

        return "jobs/list";
    }

    // Run job manually
    @PostMapping("/run/{id}")
    public String runJob(@PathVariable Long id) {
        jobExecutionService.executeJob(id);
        return "redirect:/executions";
    }

    // Disable automatic job scheduling
    @PostMapping("/disable/{id}")
    public String disableJob(@PathVariable Long id) {
        Job job = jobService.getJobById(id);
        job.setEnabled(false);
        jobService.updateJob(id, job);
        return "redirect:/jobs";
    }

    // Enable automatic job scheduling
    @PostMapping("/enable/{id}")
    public String enableJob(@PathVariable Long id) {
        Job job = jobService.getJobById(id);
        job.setEnabled(true);
        jobService.updateJob(id, job);
        return "redirect:/jobs";
    }
}

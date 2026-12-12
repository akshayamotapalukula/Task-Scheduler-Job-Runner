
package com.scheduler.controller;

import com.scheduler.model.JobLog;
import com.scheduler.service.JobLogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/logs")
public class LogController {

    private final JobLogService jobLogService;

    public LogController(JobLogService jobLogService) {
        this.jobLogService = jobLogService;
    }

    @GetMapping
    public String listLogs(Model model) {
        model.addAttribute("logs", jobLogService.getAllLogs());
        return "logs/list";
    }

    @GetMapping("/execution/{executionId}")
    public String viewLogs(@PathVariable Long executionId, Model model) {
        List<JobLog> logs =
                jobLogService.getLogsByExecution(executionId);

        model.addAttribute("logs", logs);
        model.addAttribute("executionId", executionId);

        return "logs/detail";
    }
}

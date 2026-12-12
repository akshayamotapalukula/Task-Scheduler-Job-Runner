
package com.scheduler.controller;

import com.scheduler.service.JobExecutionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/executions")
public class ExecutionController {

    private final JobExecutionService executionService;

    public ExecutionController(
            JobExecutionService executionService) {
        this.executionService = executionService;
    }

    @GetMapping
    public String listExecutions(Model model) {

        model.addAttribute(
            "executions",
            executionService.getAllExecutions()
        );

        return "executions/list";
    }

    @GetMapping("/detail/{id}")
    public String executionDetails(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
            "execution",
            executionService.getExecutionById(id)
        );

        return "executions/detail";
    }
}

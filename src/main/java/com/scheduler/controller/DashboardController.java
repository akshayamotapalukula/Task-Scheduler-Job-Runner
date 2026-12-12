
package com.scheduler.controller;

import com.scheduler.service.DashboardMonitoringService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardMonitoringService monitoringService;

    public DashboardController(
            DashboardMonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalJobs",
                monitoringService.getTotalJobs());

        model.addAttribute("activeJobs",
                monitoringService.getActiveJobs());

        model.addAttribute("disabledJobs",
                monitoringService.getDisabledJobs());

        model.addAttribute("totalExecutions",
                monitoringService.getTotalExecutions());

        model.addAttribute("successfulExecutions",
                monitoringService.getSuccessfulExecutions());

        model.addAttribute("failedExecutions",
                monitoringService.getFailedExecutions());

        return "dashboard/index";
    }
}

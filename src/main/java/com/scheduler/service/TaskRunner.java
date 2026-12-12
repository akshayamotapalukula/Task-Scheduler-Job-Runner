
package com.scheduler.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TaskRunner {

    public String execute(String command) {

        switch (command.toUpperCase()) {

            case "BACKUP_SIMULATION":
                return performBackup();

            case "REPORT_GENERATION":
                return generateReport();

            case "EMAIL_SIMULATION":
                return sendEmail();

            default:
                throw new IllegalArgumentException(
                    "Unsupported job command: " + command
                );
        }
    }

    private String performBackup() {
        return "Database backup simulation completed successfully at "
                + LocalDateTime.now();
    }

    private String generateReport() {
        return "Report generated successfully at "
                + LocalDateTime.now();
    }

    private String sendEmail() {
        return "Email notification simulation completed at "
                + LocalDateTime.now();
    }
}

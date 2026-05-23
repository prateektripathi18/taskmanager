package com.taskmanager.controller;

import com.taskmanager.dto.DashboardResponse;
import com.taskmanager.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/{projectId}")
    public DashboardResponse getDashboard(
            @PathVariable Long projectId,
            Authentication authentication
    ) {

        return dashboardService.getProjectDashboard(
                projectId,
                authentication
        );
    }
}
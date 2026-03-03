package org.example.smarturbanparking.controller;

import org.example.smarturbanparking.dto.OwnerDashboardResponse;
import org.example.smarturbanparking.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/owner/{ownerId}")
    public OwnerDashboardResponse getOwnerDashboard(
            @PathVariable Long ownerId) {

        return dashboardService.getOwnerDashboard(ownerId);
    }
}
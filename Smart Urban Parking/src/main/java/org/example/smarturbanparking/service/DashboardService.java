package org.example.smarturbanparking.service;

import org.example.smarturbanparking.dto.AgentDashboardResponse;
import org.example.smarturbanparking.dto.OwnerDashboardResponse;

public interface DashboardService {

    OwnerDashboardResponse getOwnerDashboard(Long ownerId);
    AgentDashboardResponse getAgentDashboard();
}
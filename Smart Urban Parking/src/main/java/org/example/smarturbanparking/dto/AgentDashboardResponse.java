package org.example.smarturbanparking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AgentDashboardResponse {

    private double totalCommissionEarned;
    private double totalRevenueHandled;
    private long totalBookings;
    private long totalOwners;

    private double todayCommission;
    private double todayRevenue;

    private double monthlyCommission;
    private double monthlyRevenue;
}
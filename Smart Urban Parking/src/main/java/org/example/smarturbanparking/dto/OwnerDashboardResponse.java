package org.example.smarturbanparking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OwnerDashboardResponse {

    private double totalEarnings;
    private long totalBookings;
    private double totalCommissionPaid;

    private double todayEarnings;
    private long todayBookings;

    private double monthlyEarnings;
    private long monthlyBookings;
}
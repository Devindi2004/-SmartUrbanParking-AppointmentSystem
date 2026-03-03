package org.example.smarturbanparking.service.impl;

import org.example.smarturbanparking.dto.AgentDashboardResponse;
import org.example.smarturbanparking.dto.OwnerDashboardResponse;
import org.example.smarturbanparking.entity.User;
import org.example.smarturbanparking.repository.TransactionRepository;
import org.example.smarturbanparking.repository.UserRepository;
import org.example.smarturbanparking.service.DashboardService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public DashboardServiceImpl(UserRepository userRepository,
                                TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public OwnerDashboardResponse getOwnerDashboard(Long ownerId) {

        // TOTAL
        double totalEarnings = transactionRepository.getTotalOwnerEarnings(ownerId);
        long totalBookings = transactionRepository.getTotalBookings(ownerId);
        double totalCommission = transactionRepository.getTotalCommissionPaid(ownerId);

        // TODAY
        LocalDateTime todayStart = LocalDate.now().atStartOfDay();
        LocalDateTime todayEnd = LocalDate.now().atTime(23,59,59);

        double todayEarnings =
                transactionRepository.getTodayOwnerEarnings(ownerId, todayStart, todayEnd);

        long todayBookings =
                transactionRepository.getTodayOwnerBookings(ownerId, todayStart, todayEnd);

        // MONTH
        LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
        LocalDateTime monthStart = firstDay.atStartOfDay();
        LocalDateTime monthEnd = LocalDate.now().atTime(23,59,59);

        double monthlyEarnings =
                transactionRepository.getMonthlyOwnerEarnings(ownerId, monthStart, monthEnd);

        long monthlyBookings =
                transactionRepository.getMonthlyOwnerBookings(ownerId, monthStart, monthEnd);

        return new OwnerDashboardResponse(
                totalEarnings,
                totalBookings,
                totalCommission,
                todayEarnings,
                todayBookings,
                monthlyEarnings,
                monthlyBookings
        );
    }

    @Override
    public AgentDashboardResponse getAgentDashboard() {

        // TOTAL
        double totalCommissionEarned = transactionRepository.getTotalPlatformCommission();
        double totalRevenueHandled = transactionRepository.getTotalRevenue();
        long totalBookings = transactionRepository.getTotalTransactions();
        long totalOwners = userRepository.countByRole(User.Role.OWNER);

        // TODAY
        LocalDateTime todayStart = LocalDate.now().atStartOfDay();
        LocalDateTime todayEnd = LocalDate.now().atTime(23,59,59);

        double todayCommission =
                transactionRepository.getTodayPlatformCommission(todayStart, todayEnd);

        double todayRevenue =
                transactionRepository.getTodayPlatformRevenue(todayStart, todayEnd);

        // MONTH
        LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
        LocalDateTime monthStart = firstDay.atStartOfDay();
        LocalDateTime monthEnd = LocalDate.now().atTime(23,59,59);

        double monthlyCommission =
                transactionRepository.getMonthlyPlatformCommission(monthStart, monthEnd);

        double monthlyRevenue =
                transactionRepository.getMonthlyPlatformRevenue(monthStart, monthEnd);

        return new AgentDashboardResponse(
                totalCommissionEarned,
                totalRevenueHandled,
                totalBookings,
                totalOwners,
                todayCommission,
                todayRevenue,
                monthlyCommission,
                monthlyRevenue
        );
    }
}
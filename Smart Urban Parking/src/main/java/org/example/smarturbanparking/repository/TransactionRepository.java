package org.example.smarturbanparking.repository;

import org.example.smarturbanparking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    // ================= OWNER TOTAL =================

    @Query("""
        SELECT COALESCE(SUM(t.ownerShare),0)
        FROM Transaction t
        WHERE t.appointment.slot.owner.id = :ownerId
    """)
    double getTotalOwnerEarnings(@Param("ownerId") Long ownerId);

    @Query("""
        SELECT COUNT(t)
        FROM Transaction t
        WHERE t.appointment.slot.owner.id = :ownerId
    """)
    long getTotalBookings(@Param("ownerId") Long ownerId);

    @Query("""
        SELECT COALESCE(SUM(t.agentShare),0)
        FROM Transaction t
        WHERE t.appointment.slot.owner.id = :ownerId
    """)
    double getTotalCommissionPaid(@Param("ownerId") Long ownerId);


    // ================= PLATFORM TOTAL =================

    @Query("SELECT COALESCE(SUM(t.agentShare),0) FROM Transaction t")
    double getTotalPlatformCommission();

    @Query("SELECT COALESCE(SUM(t.totalAmount),0) FROM Transaction t")
    double getTotalRevenue();

    @Query("SELECT COUNT(t) FROM Transaction t")
    long getTotalTransactions();


    // ================= OWNER FILTER (Reusable) =================

    @Query("""
        SELECT COALESCE(SUM(t.ownerShare),0)
        FROM Transaction t
        WHERE t.appointment.slot.owner.id = :ownerId
        AND t.appointment.endTime BETWEEN :start AND :end
    """)
    double getOwnerEarningsBetween(
            @Param("ownerId") Long ownerId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query("""
        SELECT COUNT(t)
        FROM Transaction t
        WHERE t.appointment.slot.owner.id = :ownerId
        AND t.appointment.endTime BETWEEN :start AND :end
    """)
    long getOwnerBookingsBetween(
            @Param("ownerId") Long ownerId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );


    // ================= PLATFORM FILTER (Reusable) =================

    @Query("""
        SELECT COALESCE(SUM(t.agentShare),0)
        FROM Transaction t
        WHERE t.appointment.endTime BETWEEN :start AND :end
    """)
    double getPlatformCommissionBetween(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query("""
        SELECT COALESCE(SUM(t.totalAmount),0)
        FROM Transaction t
        WHERE t.appointment.endTime BETWEEN :start AND :end
    """)
    double getPlatformRevenueBetween(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}
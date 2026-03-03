package org.example.smarturbanparking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double totalAmount;
    private double agentShare;
    private double ownerShare;

    @OneToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;
}
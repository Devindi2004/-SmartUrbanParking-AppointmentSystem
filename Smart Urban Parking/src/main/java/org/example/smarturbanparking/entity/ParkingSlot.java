package org.example.smarturbanparking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parking_slot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double latitude;
    private double longitude;

    private String address;

    private boolean available;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;
}
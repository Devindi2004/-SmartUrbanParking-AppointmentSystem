package org.example.smarturbanparking.repository;

import org.example.smarturbanparking.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
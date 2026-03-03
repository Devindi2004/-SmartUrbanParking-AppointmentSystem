package org.example.smarturbanparking.service;


import org.example.smarturbanparking.entity.Appointment;

import java.util.List;

public interface AppointmentService {

    Appointment createAppointment(Appointment appointment);

    Appointment approveAppointment(Long id);

    Appointment cancelAppointment(Long id);

    List<Appointment> getAllAppointments();
}
package org.example.smarturbanparking.service.impl;

import org.example.smarturbanparking.entity.Appointment;
import org.example.smarturbanparking.entity.Transaction;
import org.example.smarturbanparking.repository.AppointmentRepository;
import org.example.smarturbanparking.repository.TransactionRepository;
import org.example.smarturbanparking.service.AppointmentService;
import org.example.smarturbanparking.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PaymentService paymentService;
    private final TransactionRepository transactionRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PaymentService paymentService,
                                  TransactionRepository transactionRepository) {
        this.appointmentRepository = appointmentRepository;
        this.paymentService = paymentService;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Appointment createAppointment(Appointment appointment) {
        appointment.setStatus(Appointment.Status.PENDING);
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment approveAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.Status.CONFIRMED);

        String qrData = "QR-" + UUID.randomUUID();
        appointment.setQrData(qrData);

        long hours = Duration.between(
                appointment.getStartTime(),
                appointment.getEndTime()
        ).toHours();

        int totalHours = (int) hours;

        double total = paymentService.calculateTotal(totalHours);
        double commission = paymentService.calculateCommission(total);
        double ownerShare = paymentService.calculateOwnerShare(total);

        Transaction transaction = Transaction.builder()
                .totalAmount(total)
                .agentShare(commission)
                .ownerShare(ownerShare)
                .appointment(appointment)
                .build();

        transactionRepository.save(transaction);

        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment cancelAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.Status.CANCELLED);

        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
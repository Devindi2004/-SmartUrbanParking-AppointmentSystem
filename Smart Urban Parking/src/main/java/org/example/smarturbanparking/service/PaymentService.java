package org.example.smarturbanparking.service;

public interface PaymentService {

    double calculateTotal(int hours);

    double calculateCommission(double total);

    double calculateOwnerShare(double total);
}
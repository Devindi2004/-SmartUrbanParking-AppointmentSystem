package org.example.smarturbanparking.service.impl;

import org.example.smarturbanparking.service.PaymentService;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public double calculateTotal(int hours) {

        if (hours <= 3) {
            return 100;
        } else {
            return 100 + ((hours - 3) * 50);
        }
    }

    @Override
    public double calculateCommission(double total) {
        return total * 0.20;
    }

    @Override
    public double calculateOwnerShare(double total) {
        return total * 0.80;
    }
}
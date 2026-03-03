package org.example.smarturbanparking.service.impl;

import org.example.smarturbanparking.service.PaymentService;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final double BASE_RATE = 100.0;
    private static final double EXTRA_RATE = 50.0;
    private static final double COMMISSION_RATE = 0.20;

    @Override
    public double calculateTotal(int hours) {

        if (hours <= 3) {
            return BASE_RATE;
        }

        return BASE_RATE + ((hours - 3) * EXTRA_RATE);
    }

    @Override
    public double calculateCommission(double total) {
        return total * COMMISSION_RATE;
    }

    @Override
    public double calculateOwnerShare(double total) {
        return total - calculateCommission(total);
    }
}
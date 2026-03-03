package org.example.smarturbanparking.controller;

import org.example.smarturbanparking.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/calculate")
    public String calculate(@RequestParam int hours) {

        double total = paymentService.calculateTotal(hours);
        double agent = paymentService.calculateCommission(total);
        double owner = paymentService.calculateOwnerShare(total);

        return "Total: " + total +
                " | Agent Share: " + agent +
                " | Owner Share: " + owner;
    }
}
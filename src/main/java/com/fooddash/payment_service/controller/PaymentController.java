package com.fooddash.payment_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @PostMapping
    public ResponseEntity<Map<String, String>> processPayement(@RequestBody Map<String, Object> paymentRequest){
        double amount = (double) paymentRequest.get("amount");

        // Simple Business logic simulation
        if (amount <= 0) {
            return ResponseEntity.badRequest().body(Map.of("status", "DECLINED", "reason", "Invalid Amount"));
        }

        return  ResponseEntity.ok(Map.of("status", "SUCCESS", "transactionId", "IXN-" + System.currentTimeMillis()));
    }
}

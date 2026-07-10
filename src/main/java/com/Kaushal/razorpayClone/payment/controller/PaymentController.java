package com.Kaushal.razorpayClone.payment.controller;

import com.Kaushal.razorpayClone.payment.dto.request.PaymentInitRequest;
import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;
import com.Kaushal.razorpayClone.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final UUID merchantId =  UUID.randomUUID();

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> initiate(@RequestBody @Valid PaymentInitRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                paymentService.initiate(merchantId,request)
        );
    }

    @PostMapping("/{paymentId}/capture")
    public ResponseEntity<PaymentResponse> capture(@PathVariable UUID paymentId){
        return ResponseEntity.ok(
               paymentService.capture(merchantId,paymentId)
        );
    }
}

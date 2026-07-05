package com.Kaushal.razorpayClone.payment.controller;

import com.Kaushal.razorpayClone.payment.dto.request.OrderCreateRequest;
import com.Kaushal.razorpayClone.payment.dto.response.OrderCreateResponse;
import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;
import com.Kaushal.razorpayClone.payment.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/orders")
public class OrderController {

    private final OrderService orderService;

    UUID merchantId =  UUID.fromString("14f3f9a4-07d6-452d-9c36-ff355fce764c");

    @PostMapping
    public ResponseEntity<OrderCreateResponse> create(@RequestBody @Valid OrderCreateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                orderService.create(merchantId,request)
        );
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderCreateResponse> getById(@PathVariable UUID orderId){
        return ResponseEntity.status(HttpStatus.OK).body(
                orderService.getById(merchantId,orderId)
        );
    }

    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<OrderCreateResponse> cancel(@PathVariable UUID orderId){
        return ResponseEntity.status(HttpStatus.OK).body(
                orderService.cancel(merchantId,orderId)
        );
    }

    @GetMapping("/{orderId}/payments")
    public ResponseEntity<List<PaymentResponse>> listPayments(@PathVariable UUID orderId){
        return ResponseEntity.status(HttpStatus.OK).body(
                orderService.listPayments(merchantId,orderId)
        );
    }
}

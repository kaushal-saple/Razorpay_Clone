package com.Kaushal.razorpayClone.payment.service;

import com.Kaushal.razorpayClone.payment.dto.request.PaymentInitRequest;
import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse initiate(UUID merchantID, PaymentInitRequest request);

    PaymentResponse capture(UUID merchantId, UUID paymentId);
}

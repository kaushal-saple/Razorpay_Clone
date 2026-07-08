package com.Kaushal.razorpayClone.payment.gateway;

import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;

public interface PaymentAdaptor {
    PaymentResult initiate(PaymentRequest request);
}

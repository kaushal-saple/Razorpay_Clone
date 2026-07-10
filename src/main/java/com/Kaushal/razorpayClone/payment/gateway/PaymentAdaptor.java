package com.Kaushal.razorpayClone.payment.gateway;

import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;

import java.util.UUID;

public interface PaymentAdaptor {
    PaymentResult initiate(PaymentRequest request);

    PaymentResult capture(PaymentMethod paymentMethod, UUID paymentId);
}

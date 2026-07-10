package com.Kaushal.razorpayClone.payment.processor.dto;

import com.Kaushal.razorpayClone.common.entity.Money;
import com.Kaushal.razorpayClone.common.enums.PaymentMethod;

import java.util.Map;
import java.util.UUID;


public record PaymentProcessorRequest(
        UUID processingId,
        UUID paymentId,
        PaymentMethod method,
        Money amount,
        Map<String,Object> methodDetails,
        String pan,
        String expiry
) {

    public static PaymentProcessorRequest card(UUID paymentId, PaymentMethod paymentMethod, Money amount, Map<String,Object> methodDetails, String pan, String expiry) {
        return new PaymentProcessorRequest(UUID.randomUUID(),paymentId,  paymentMethod, amount, methodDetails, pan, expiry);
    }

    public static PaymentProcessorRequest nonCard(UUID paymentId,PaymentMethod paymentMethod, Money amount, Map<String,Object> methodDetails) {
        return new PaymentProcessorRequest(UUID.randomUUID(),paymentId,  paymentMethod, amount, methodDetails, null, null);
    }




}

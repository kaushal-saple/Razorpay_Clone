package com.Kaushal.razorpayClone.payment.processor.strategy;

import com.Kaushal.razorpayClone.payment.processor.PaymentProcessor;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorRequest;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorResponse;

public class CardPaymentProcessor implements PaymentProcessor {
    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {
        return null;
    }
}

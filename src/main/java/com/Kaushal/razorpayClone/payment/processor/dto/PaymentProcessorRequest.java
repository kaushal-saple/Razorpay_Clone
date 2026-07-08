package com.Kaushal.razorpayClone.payment.processor.dto;

import com.Kaushal.razorpayClone.common.entity.Money;
import com.Kaushal.razorpayClone.common.enums.PaymentMethod;

import java.util.Map;

public record PaymentProcessorRequest(
    PaymentMethod method,
    Money amount,
    Map<String,Object> methodDetails

) {
}

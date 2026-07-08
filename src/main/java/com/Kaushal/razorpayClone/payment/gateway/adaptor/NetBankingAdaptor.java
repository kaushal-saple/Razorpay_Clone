package com.Kaushal.razorpayClone.payment.gateway.adaptor;

import com.Kaushal.razorpayClone.payment.gateway.PaymentAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;

public class NetBankingAdaptor implements PaymentAdaptor {
    @Override
    public PaymentResult initiate(PaymentRequest request) {
        return null;
    }
}

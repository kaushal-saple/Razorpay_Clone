package com.Kaushal.razorpayClone.payment.gateway.adaptor;

import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.gateway.PaymentAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class CardPaymentadaptor implements PaymentAdaptor {
    @Override
    public PaymentResult initiate(PaymentRequest request) {
        return null;
    }

    @Override
    public PaymentResult capture(PaymentMethod paymentMethod, UUID paymentId) {
        return null;
    }
}

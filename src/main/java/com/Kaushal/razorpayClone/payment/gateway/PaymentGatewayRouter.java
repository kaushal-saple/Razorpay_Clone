package com.Kaushal.razorpayClone.payment.gateway;

import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@RequiredArgsConstructor
@Component
public class PaymentGatewayRouter {

    private final Map<PaymentMethod,PaymentAdaptor> paymentAdaptors;

    public PaymentResult initiate(PaymentRequest request){
        PaymentAdaptor paymentAdaptor = paymentAdaptors.get(request.method());
        if(paymentAdaptor == null){
            throw new IllegalArgumentException("No payment adaptor register for method: " + request.method());
        }

       return paymentAdaptor.initiate(request);

    }

}

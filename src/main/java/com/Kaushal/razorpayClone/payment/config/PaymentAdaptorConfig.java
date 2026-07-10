package com.Kaushal.razorpayClone.payment.config;


import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.gateway.PaymentAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.adaptor.CardPaymentadaptor;
import com.Kaushal.razorpayClone.payment.gateway.adaptor.NetBankingAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.adaptor.UpiPaymentAdaptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class PaymentAdaptorConfig {

    private final NetBankingAdaptor netBankingAdaptor;
    private final UpiPaymentAdaptor upiPaymentAdaptor;
    private final CardPaymentadaptor cardPaymentadaptor;

    @Bean
    public Map<PaymentMethod, PaymentAdaptor> paymentAdaptors() {
        return Map.of(
                PaymentMethod.CARD ,cardPaymentadaptor,
                PaymentMethod.UPI, upiPaymentAdaptor,
                PaymentMethod.NETBANKING, netBankingAdaptor
        );
    }
}

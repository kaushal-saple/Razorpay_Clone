package com.Kaushal.razorpayClone.payment.config;


import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.gateway.PaymentAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.adaptor.CardPaymentadaptor;
import com.Kaushal.razorpayClone.payment.gateway.adaptor.NetBankingAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.adaptor.UpiPaymentAdaptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class PaymentAdaptorConfig {

    @Bean
    public Map<PaymentMethod, PaymentAdaptor> paymentAdaptors() {
        return Map.of(
                PaymentMethod.CARD , new CardPaymentadaptor(),
                PaymentMethod.UPI, new UpiPaymentAdaptor(),
                PaymentMethod.NETBANKING,new NetBankingAdaptor()
        );
    }
}

package com.Kaushal.razorpayClone.payment.config;

import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.processor.PaymentProcessor;
import com.Kaushal.razorpayClone.payment.processor.strategy.CardPaymentProcessor;
import com.Kaushal.razorpayClone.payment.processor.strategy.NetBankingProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class PaymentProcessorConfig {

    @Bean
    public Map<PaymentMethod,  PaymentProcessor> paymentProcessors() {
        return Map.of(
            PaymentMethod.CARD, new CardPaymentProcessor(),
            PaymentMethod.UPI, new NetBankingProcessor(),
            PaymentMethod.NETBANKING, new NetBankingProcessor()
        );
    }
}

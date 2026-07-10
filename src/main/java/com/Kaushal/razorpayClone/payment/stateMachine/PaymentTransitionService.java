package com.Kaushal.razorpayClone.payment.stateMachine;


import com.Kaushal.razorpayClone.common.enums.PaymentActor;
import com.Kaushal.razorpayClone.common.enums.PaymentEvent;
import com.Kaushal.razorpayClone.common.enums.PaymentStatus;
import com.Kaushal.razorpayClone.payment.entity.Payment;
import com.Kaushal.razorpayClone.payment.entity.PaymentTransitionLog;
import com.Kaushal.razorpayClone.payment.repository.PaymentTransitionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentTransitionService {

    private PaymentStateMachine paymentStateMachine;
    private PaymentTransitionLogRepository paymentTransitionLogRepository;

    public PaymentStatus apply(Payment payment, PaymentEvent event) {
        PaymentStatus next = paymentStateMachine.transition(payment.getStatus(), event);
        payment.setStatus(next);
        PaymentTransitionLog log = PaymentTransitionLog.builder()
                .payment(payment)
                .fromStatus(payment.getStatus())
                .event(event)
                .toStatus(next)
                .actor(PaymentActor.SYSTEM)
                .occurredAt(LocalDateTime.now())
                .build();

        paymentTransitionLogRepository.save(log);
        return next;
    }

}

package com.Kaushal.razorpayClone.payment.service.impl;

import com.Kaushal.razorpayClone.common.enums.OrderStatus;
import com.Kaushal.razorpayClone.common.enums.PaymentEvent;
import com.Kaushal.razorpayClone.common.enums.PaymentStatus;
import com.Kaushal.razorpayClone.common.exception.BusinessRuleViolationException;
import com.Kaushal.razorpayClone.common.exception.ResourceNotFoundException;
import com.Kaushal.razorpayClone.payment.dto.request.PaymentInitRequest;
import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;
import com.Kaushal.razorpayClone.payment.entity.OrderRecord;
import com.Kaushal.razorpayClone.payment.entity.Payment;
import com.Kaushal.razorpayClone.payment.gateway.PaymentGatewayRouter;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;
import com.Kaushal.razorpayClone.payment.mapper.PaymentMapper;
import com.Kaushal.razorpayClone.payment.processor.PaymentProcessorRoute;
import com.Kaushal.razorpayClone.payment.repository.OrderRepository;
import com.Kaushal.razorpayClone.payment.repository.PaymentRepository;
import com.Kaushal.razorpayClone.payment.service.PaymentService;
import com.Kaushal.razorpayClone.payment.stateMachine.PaymentTransitionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentGatewayRouter paymentGatewayRouter;
    private final PaymentMapper paymentMapper;
    private final PaymentTransitionService paymentTransitionService;

    @Override
    @Transactional
    public PaymentResponse initiate(UUID merchantId, PaymentInitRequest request) {

        OrderRecord orderRecord = orderRepository.findByIdAndMerchantId(merchantId, request.orderId()).
                orElseThrow(()-> new ResourceNotFoundException("order", request.orderId()));

        if(orderRecord.getOrderStatus() != OrderStatus.CREATED && orderRecord.getOrderStatus() != OrderStatus.ATTEMPTED) {
            throw new BusinessRuleViolationException("ORDER_NOT_PAYABLE",
                    "Order cannot accept payment in status: "+orderRecord.getOrderStatus());
        }

        orderRecord.setOrderStatus(OrderStatus.ATTEMPTED);
        orderRecord.setAttempts(orderRecord.getAttempts() + 1);

        Payment payment = Payment.builder()
                .amount(orderRecord.getAmount())
                .merchantId(merchantId)
                .method(request.method())
                .order(orderRecord)
                .status(PaymentStatus.CREATED)
                .methodDetails(request.methodDetails())
                .build();
        paymentRepository.save(payment);

        PaymentRequest paymentRequest = new PaymentRequest(
                payment.getId(),
                orderRecord.getId(),
                merchantId,
                orderRecord.getAmount(),
                payment.getMethod(),
                payment.getMethodDetails()
        );

        PaymentResult result = paymentGatewayRouter.initiate(paymentRequest);

        switch (result){
            case PaymentResult.Pending pending -> payment.setProcessorReference(pending.registrationRef());
            case PaymentResult.Failure failure -> {
                paymentTransitionService.apply(payment, PaymentEvent.AUTHORIZE_FAIL);
                payment.setErrorDescription(failure.errorDescription());
            }

            case PaymentResult.Success success -> payment.setProcessorReference(success.bankReference()); //look for it later
        }

        payment = paymentRepository.save(payment);
        orderRepository.save(orderRecord);


        return paymentMapper.toPaymentResponse(payment);
    }

    @Override
    @Transactional
    public PaymentResponse capture(UUID merchantId, UUID paymentId) {
        Payment payment = paymentRepository.findByIdAndMerchantId(paymentId,merchantId).
                orElseThrow(() -> new ResourceNotFoundException("payment", paymentId));


        paymentTransitionService.apply(payment, PaymentEvent.CAPTURE_REQUEST);

        PaymentResult result = paymentGatewayRouter.capture(payment.getMethod(), paymentId);

        if(result instanceof PaymentResult.Success success) {
            log.info("Payment captured, Payment ID: {}", paymentId);
            paymentTransitionService.apply(payment, PaymentEvent.CAPTURE_SUCCESS);
            payment.setCapturedAt(LocalDateTime.now());

        }else if(result instanceof PaymentResult.Failure failure) {
            log.warn("Payment captured failed, Payment ID: {}", paymentId);
            paymentTransitionService.apply(payment, PaymentEvent.CAPTURE_FAIL);
            payment.setErrorCode(failure.errorCode());
            payment.setErrorDescription(failure.errorDescription());
        }
        paymentRepository.save(payment);
        return paymentMapper.toPaymentResponse(payment);
    }
}

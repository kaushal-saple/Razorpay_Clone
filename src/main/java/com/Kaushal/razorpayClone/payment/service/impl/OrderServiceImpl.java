package com.Kaushal.razorpayClone.payment.service.impl;

import com.Kaushal.razorpayClone.common.enums.OrderStatus;
import com.Kaushal.razorpayClone.common.exception.BusinessRuleViolationException;
import com.Kaushal.razorpayClone.common.exception.DuplicateResourceException;
import com.Kaushal.razorpayClone.common.exception.ResourceNotFoundException;

import com.Kaushal.razorpayClone.payment.dto.request.OrderCreateRequest;
import com.Kaushal.razorpayClone.payment.dto.response.OrderCreateResponse;
import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;
import com.Kaushal.razorpayClone.payment.entity.OrderRecord;
import com.Kaushal.razorpayClone.payment.entity.Payment;

import com.Kaushal.razorpayClone.payment.mapper.OrderMapper;
import com.Kaushal.razorpayClone.payment.mapper.PaymentMapper;
import com.Kaushal.razorpayClone.payment.repository.OrderRepository;
import com.Kaushal.razorpayClone.payment.repository.PaymentRepository;
import com.Kaushal.razorpayClone.payment.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final OrderMapper orderMapper;


    @Value("${payment.order.default-order-expiry-minutes:30}")
    private int defaultOrderExpiryMinute;

    @Override
    @Transactional
    public OrderCreateResponse create(UUID merchantId, OrderCreateRequest request) {

        if(request.receipt()!=null && orderRepository.existsByMerchantIdAndReceipt(merchantId, request.receipt())){
            throw new DuplicateResourceException("ORDER_RECEIPT_DUPLICATE", "Order with receipt already exists: " + request.receipt());
        }
        OrderRecord orderRecord = OrderRecord.builder()
                .amount(request.amount())
                .orderStatus(OrderStatus.CREATED)
                .notes(request.notes())
                .receipt(request.receipt())
                .merchantId(merchantId)
                .expiresAt(request.expiresAt()!=null? request.expiresAt():
                        LocalDateTime.now().plusMinutes(defaultOrderExpiryMinute))
                .build();

        OrderRecord savedOrderRecord =  orderRepository.save(orderRecord);
        return orderMapper.toResponse(savedOrderRecord);
    }

    @Override
    @Transactional
    public OrderCreateResponse getById(UUID merchantId, UUID orderId) {
        OrderRecord orderRecord = orderRepository.findByIdAndMerchantId(orderId,merchantId)
                .orElseThrow(()->new ResourceNotFoundException("order", orderId));
        return orderMapper.toResponse(orderRecord);

    }

    @Override
    @Transactional
    public OrderCreateResponse cancel(UUID merchantId, UUID orderId) {
        OrderRecord orderRecord = orderRepository.findByIdAndMerchantId(orderId,merchantId)
                .orElseThrow(()->new ResourceNotFoundException("order", orderId));

        if(orderRecord.getOrderStatus()==OrderStatus.CANCELLED || orderRecord.getOrderStatus()==OrderStatus.PAID){
            throw new BusinessRuleViolationException("ORDER_CANNOT_CANCEL","cannot cancel order with status " + orderRecord.getOrderStatus());
        }
        orderRecord.setOrderStatus(OrderStatus.CANCELLED);
        orderRepository.save(orderRecord);

        return orderMapper.toResponse(orderRecord);
    }

    @Override
    public List<PaymentResponse> listPayments(UUID merchantId, UUID orderId) {
        OrderRecord orderRecord =  orderRepository.findByIdAndMerchantId(orderId,merchantId)
                .orElseThrow(()->new ResourceNotFoundException("order", orderId));
        List<Payment> paymentList = paymentRepository.findByOrder(orderRecord);
        return paymentMapper.toResponse(paymentList);
    }


}

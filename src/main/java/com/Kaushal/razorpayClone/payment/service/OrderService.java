package com.Kaushal.razorpayClone.payment.service;


import com.Kaushal.razorpayClone.payment.dto.request.OrderCreateRequest;
import com.Kaushal.razorpayClone.payment.dto.response.OrderCreateResponse;
import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;

import java.util.List;
import java.util.UUID;


public interface OrderService {
    OrderCreateResponse create(UUID merchantId,  OrderCreateRequest request);

    OrderCreateResponse getById(UUID merchantId, UUID orderId);

    OrderCreateResponse cancel(UUID merchantId, UUID orderId);

    List<PaymentResponse> listPayments(UUID merchantId, UUID id);
}

package com.Kaushal.razorpayClone.payment.dto.response;

import com.Kaushal.razorpayClone.common.entity.Money;
import com.Kaushal.razorpayClone.common.enums.OrderStatus;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public record OrderCreateResponse(
        UUID id,
        UUID merchantId,
        String receipt,
        Money amount,
        OrderStatus status,
        Integer attempts,
        Map<String, Object> notes,
        LocalDateTime expiresAt,
        LocalDateTime createdAt

) { }

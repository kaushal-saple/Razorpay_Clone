package com.Kaushal.razorpayClone.merchant.dto.response;

import com.Kaushal.razorpayClone.common.enums.Environment;

import java.util.UUID;


public record ApiKeyCreateResponse(
        UUID id,
        String keyId,
        String keySecret,
        Environment environment

) {
}

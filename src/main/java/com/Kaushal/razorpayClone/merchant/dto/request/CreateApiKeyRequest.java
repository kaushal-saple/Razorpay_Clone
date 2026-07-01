package com.Kaushal.razorpayClone.merchant.dto.request;

import com.Kaushal.razorpayClone.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}

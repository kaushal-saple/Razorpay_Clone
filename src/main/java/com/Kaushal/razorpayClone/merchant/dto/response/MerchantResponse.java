package com.Kaushal.razorpayClone.merchant.dto.response;

import com.Kaushal.razorpayClone.common.enums.BusinessType;
import com.Kaushal.razorpayClone.common.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus

) {
}

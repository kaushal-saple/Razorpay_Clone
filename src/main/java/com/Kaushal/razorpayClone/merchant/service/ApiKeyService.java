package com.Kaushal.razorpayClone.merchant.service;

import com.Kaushal.razorpayClone.merchant.dto.request.CreateApiKeyRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyCreateResponse;

import java.util.UUID;

public interface ApiKeyService {
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request);

}

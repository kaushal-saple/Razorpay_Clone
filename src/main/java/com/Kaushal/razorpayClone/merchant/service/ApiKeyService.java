package com.Kaushal.razorpayClone.merchant.service;

import com.Kaushal.razorpayClone.merchant.dto.request.CreateApiKeyRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyCreateResponse;
import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyResponse;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request);

    List<ApiKeyResponse> listByMerchant(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
}

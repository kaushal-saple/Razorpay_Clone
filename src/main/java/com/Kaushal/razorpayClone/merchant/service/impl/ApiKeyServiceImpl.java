package com.Kaushal.razorpayClone.merchant.service.impl;

import com.Kaushal.razorpayClone.common.exception.ResourceNotFoundException;
import com.Kaushal.razorpayClone.merchant.dto.request.CreateApiKeyRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyCreateResponse;
import com.Kaushal.razorpayClone.merchant.entity.ApiKey;
import com.Kaushal.razorpayClone.merchant.entity.Merchant;
import com.Kaushal.razorpayClone.merchant.repository.ApiKeyRepository;
import com.Kaushal.razorpayClone.merchant.repository.MerchantRepository;
import com.Kaushal.razorpayClone.merchant.service.ApiKeyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApiKeyServiceImpl implements ApiKeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;


    @Override
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("resource", merchantId)
        );

        String keyId = "random_key";
        String rawSecret ="random_secret";

        ApiKey apiKey = ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)
                .environment(request.environment())
                .build();

        apiKeyRepository.save(apiKey);

        ApiKeyCreateResponse apiKeyCreateResponse = new ApiKeyCreateResponse(
                apiKey.getId(),
                apiKey.getKeyId(),
                rawSecret,
                apiKey.getEnvironment());

        return apiKeyCreateResponse;
    }
}

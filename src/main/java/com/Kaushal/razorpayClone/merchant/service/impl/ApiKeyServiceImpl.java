package com.Kaushal.razorpayClone.merchant.service.impl;

import com.Kaushal.razorpayClone.common.exception.ResourceNotFoundException;
import com.Kaushal.razorpayClone.common.util.RandomizerUtil;
import com.Kaushal.razorpayClone.merchant.dto.request.CreateApiKeyRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyCreateResponse;
import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyResponse;
import com.Kaushal.razorpayClone.merchant.entity.ApiKey;
import com.Kaushal.razorpayClone.merchant.entity.Merchant;
import com.Kaushal.razorpayClone.merchant.mapper.ApiKeyMapper;
import com.Kaushal.razorpayClone.merchant.repository.ApiKeyRepository;
import com.Kaushal.razorpayClone.merchant.repository.MerchantRepository;
import com.Kaushal.razorpayClone.merchant.service.ApiKeyService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class ApiKeyServiceImpl implements ApiKeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;
    private final ApiKeyMapper apiKeyMapper;


    @Override
    @Transactional
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("resource", merchantId)
        );

        String keyId = "rzp_" + request.environment().name() + RandomizerUtil.randonBase64(32);
        String rawSecret ="random_secret";

        ApiKey apiKey = ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)
                .environment(request.environment())
                .build();

        apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(
                apiKey.getId(),
                apiKey.getKeyId(),
                rawSecret,
                apiKey.getEnvironment());


    }

    @Override
    public List<ApiKeyResponse> listByMerchant(UUID merchantId) {

        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("resource", merchantId)
                );
        List<ApiKey> list =  apiKeyRepository.findByMerchant_Id(merchantId);
        return apiKeyMapper.toResponse(list);
    }

    @Override
    @Transactional
    public void revoke(UUID merchantId, UUID keyId) {
        ApiKey fetchedApiKey =  apiKeyRepository.findById(keyId)
                .filter(apiKey -> apiKey.getMerchant().getId().equals(merchantId))
                .orElseThrow( ()-> new ResourceNotFoundException("APIKEY", keyId));

        fetchedApiKey.setEnabled(false);
        apiKeyRepository.save(fetchedApiKey);

    }

    @Override
    @Transactional
    public ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId) {
        ApiKey fetchedApiKey = apiKeyRepository.findById(keyId)
                .filter(apiKey -> apiKey.getMerchant().getId().equals(merchantId))
                .orElseThrow( ()-> new ResourceNotFoundException("APIKEY", keyId));

        if(!fetchedApiKey.isEnabled()){
            throw new RuntimeException("Cannot rotate a disabled key");
        }

        String newRawSecret = RandomizerUtil.randonBase64(32);
        fetchedApiKey.setPreviousKeySecretHash(fetchedApiKey.getKeySecretHash());
        fetchedApiKey.setKeySecretHash(newRawSecret);
        fetchedApiKey.setRotatedAt(LocalDateTime.now());
        fetchedApiKey.setGracePeriodExpiresAt(LocalDateTime.now().plusHours(24));

        fetchedApiKey =  apiKeyRepository.save(fetchedApiKey);

        return new ApiKeyCreateResponse(
                fetchedApiKey.getId(),
                fetchedApiKey.getKeyId(),
                newRawSecret,
                fetchedApiKey.getEnvironment());

    }


}

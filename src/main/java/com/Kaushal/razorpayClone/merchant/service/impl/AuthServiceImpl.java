package com.Kaushal.razorpayClone.merchant.service.impl;

import com.Kaushal.razorpayClone.common.enums.MerchantStatus;
import com.Kaushal.razorpayClone.common.enums.UserRole;
import com.Kaushal.razorpayClone.common.exception.DuplicateResourceException;
import com.Kaushal.razorpayClone.merchant.dto.request.MerchantSignupRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.MerchantResponse;
import com.Kaushal.razorpayClone.merchant.entity.AppUser;
import com.Kaushal.razorpayClone.merchant.entity.Merchant;
import com.Kaushal.razorpayClone.merchant.repository.AppUserRepository;
import com.Kaushal.razorpayClone.merchant.repository.MerchantRepository;
import com.Kaushal.razorpayClone.merchant.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final MerchantRepository merchantRepository;
    private final AppUserRepository appUserRepository;



    @Override
    @Transactional
    public MerchantResponse signup(MerchantSignupRequest request) {
        if(merchantRepository.existsByEmail(request.email())){
            throw new DuplicateResourceException("DUPLICATE_MERCHANT_EMAIL",
                    "Merchant with email already exists: " + request.email());
        }

        Merchant merchant = Merchant.builder()
                .name(request.name())
                .email(request.email())
                .businessName(request.businessName())
                .businessType(request.businessType())
                .merchantStatus(MerchantStatus.PENDING_KYC)
                .build();

        merchantRepository.save(merchant);

        AppUser  appUser = AppUser.builder()
                .email(request.email())
                .passwordHash(request.password())
                .merchant(merchant)
                .role(UserRole.ADMIN)
                .build();

        appUserRepository.save(appUser);


        return new MerchantResponse(merchant.getId(),
                merchant.getName(),
                merchant.getEmail(),
                merchant.getBusinessName(),
                merchant.getBusinessType(),
                merchant.getMerchantStatus()
        );
    }
}

package com.Kaushal.razorpayClone.merchant.service;

import com.Kaushal.razorpayClone.merchant.dto.request.MerchantSignupRequest;
import com.Kaushal.razorpayClone.merchant.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);
}

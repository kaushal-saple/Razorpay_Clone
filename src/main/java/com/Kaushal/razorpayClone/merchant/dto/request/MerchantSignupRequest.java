package com.Kaushal.razorpayClone.merchant.dto.request;

import com.Kaushal.razorpayClone.common.enums.BusinessType;
import jakarta.validation.constraints.*;


public record MerchantSignupRequest(

        @NotNull
        @Size(max=50 , message = "Name should not be more than 50 characters long")
        String name,

        @NotNull(message = "email is required")
        @Email
        String email,

        @NotNull(message = "password is required")
        String password,

        @Size(max = 50, message = "Name should not be more than 50 characters long" )
        String businessName,

        BusinessType businessType
){

}

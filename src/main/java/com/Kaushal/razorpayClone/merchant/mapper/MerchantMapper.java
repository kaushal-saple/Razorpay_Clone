package com.Kaushal.razorpayClone.merchant.mapper;


import com.Kaushal.razorpayClone.merchant.dto.response.MerchantResponse;
import com.Kaushal.razorpayClone.merchant.entity.Merchant;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerchantMapper {

    MerchantResponse toResponse(Merchant merchant);
}

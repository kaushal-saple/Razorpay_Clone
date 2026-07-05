package com.Kaushal.razorpayClone.merchant.mapper;



import com.Kaushal.razorpayClone.merchant.dto.response.ApiKeyResponse;
import com.Kaushal.razorpayClone.merchant.entity.ApiKey;
import com.Kaushal.razorpayClone.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {

    List<ApiKeyResponse> toResponse(List<ApiKey> apiKeys);
}

package com.Kaushal.razorpayClone.payment.mapper;

import com.Kaushal.razorpayClone.payment.dto.response.OrderCreateResponse;
import com.Kaushal.razorpayClone.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    OrderCreateResponse toResponse(OrderRecord order);

}

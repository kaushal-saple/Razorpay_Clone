package com.Kaushal.razorpayClone.payment.mapper;


import com.Kaushal.razorpayClone.payment.dto.response.PaymentResponse;
import com.Kaushal.razorpayClone.payment.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;


import java.util.List;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentMapper {

    @Mapping(source = "orderId" , target = "order.id")
    List<PaymentResponse> toResponse(List<Payment> paymentList);

    PaymentResponse toPaymentResponse(Payment payment);
}

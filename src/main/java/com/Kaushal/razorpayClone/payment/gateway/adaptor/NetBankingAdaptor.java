package com.Kaushal.razorpayClone.payment.gateway.adaptor;

import com.Kaushal.razorpayClone.common.enums.PaymentMethod;
import com.Kaushal.razorpayClone.payment.gateway.PaymentAdaptor;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentRequest;
import com.Kaushal.razorpayClone.payment.gateway.dto.PaymentResult;
import com.Kaushal.razorpayClone.payment.processor.PaymentProcessorRoute;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorRequest;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Component
public class NetBankingAdaptor implements PaymentAdaptor {

    private final PaymentProcessorRoute paymentProcessorRoute;

    @Override
    public PaymentResult initiate(PaymentRequest request){
        log.info("Initiating Payment with NetBanking , Payment ID: {}", request.paymentId());

        try{
            PaymentProcessorRequest paymentProcessorRequest = PaymentProcessorRequest.nonCard(
                    request.paymentId(),
                    PaymentMethod.NETBANKING,
                    request.amount(),
                    request.methodDetails()
            );

            PaymentProcessorResponse paymentProcessorResponse = paymentProcessorRoute.charge(paymentProcessorRequest);

            return switch(paymentProcessorResponse){
                case PaymentProcessorResponse.Pending  pending-> new PaymentResult.Pending(pending.processorReference());
                case PaymentProcessorResponse.Success success -> new PaymentResult.Success(success.bankReference());
                case PaymentProcessorResponse.Failure failure-> new PaymentResult.Failure(failure.errorCode(),failure.errorDescription());
            };
        }catch(Exception e){
            log.warn("NetBanking failed with paymentId: {}", request.paymentId());
            return new PaymentResult.Failure("NBK_FAILED",e.getMessage());
        }

    }

    @Override
    public PaymentResult capture(PaymentMethod paymentMethod, UUID paymentId) {
        return new PaymentResult.Success("NBK_CAPTURED");

    }
}

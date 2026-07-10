package com.Kaushal.razorpayClone.payment.processor.strategy;

import com.Kaushal.razorpayClone.common.util.RandomizerUtil;
import com.Kaushal.razorpayClone.payment.processor.PaymentProcessor;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorRequest;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorResponse;

public class UpiPaymentProcessor implements PaymentProcessor {
    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {
        final String VPA_CODE_FAIL = "ok@axisfail";

        String BANK_CODE = request.methodDetails()!=null?
                request.methodDetails().get("BANK").toString():null;


        if(VPA_CODE_FAIL.equals(BANK_CODE)){
            return new PaymentProcessorResponse.Failure("UPI_REJECTED",
                    "Bank rejected the transaction registration");
        }

        String processorRef = "UPI_PROCESSOR_"+ RandomizerUtil.randonBase64(26);
        return new PaymentProcessorResponse.Success(processorRef);

    }
}

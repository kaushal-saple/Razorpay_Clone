package com.Kaushal.razorpayClone.payment.processor.strategy;

import com.Kaushal.razorpayClone.common.util.RandomizerUtil;
import com.Kaushal.razorpayClone.payment.processor.PaymentProcessor;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorRequest;
import com.Kaushal.razorpayClone.payment.processor.dto.PaymentProcessorResponse;

public class NetBankingProcessor implements PaymentProcessor {
    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {

        final String BANK_CODE_FAIL = "BANK_CODE_FAIL";

        String BANK_CODE = request.methodDetails()!=null?
                request.methodDetails().get("BANK").toString():null;


        if(BANK_CODE_FAIL.equals(BANK_CODE)){
            return new PaymentProcessorResponse.Failure("BANK_REJECTED",
                    "Bank rejected the transaction registration");
        }

        String processorRef = "NBK_PROCESSOR_"+ RandomizerUtil.randonBase64(26);
        return new PaymentProcessorResponse.Success(processorRef);
    }
}

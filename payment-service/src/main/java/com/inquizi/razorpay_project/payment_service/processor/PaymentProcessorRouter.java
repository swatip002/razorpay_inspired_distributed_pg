package com.inquizi.razorpay_project.payment_service.processor;

import com.inquizi.razorpay_project.common_lib.dto.PaymentProcessorRequest;
import com.inquizi.razorpay_project.common_lib.dto.PaymentProcessorResponse;
import com.inquizi.razorpay_project.common_lib.enums.PaymentMethod;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class PaymentProcessorRouter {
    private final Map<PaymentMethod, PaymentProcessor> paymentProcessors;

    public PaymentProcessorResponse charge(PaymentProcessorRequest request){
        PaymentProcessor paymentProcessor = paymentProcessors.get(request.method());
        if(paymentProcessor == null){
            throw new IllegalArgumentException("No payment processor registered for method: "+request.method());
        }
        return paymentProcessor.charge(request);
    }
}

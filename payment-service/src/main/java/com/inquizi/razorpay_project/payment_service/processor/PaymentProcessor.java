package com.inquizi.razorpay_project.payment_service.processor;

import com.inquizi.razorpay_project.common_lib.dto.PaymentProcessorRequest;
import com.inquizi.razorpay_project.common_lib.dto.PaymentProcessorResponse;

public interface PaymentProcessor {

    PaymentProcessorResponse charge(PaymentProcessorRequest request);
}

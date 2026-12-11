package com.inquizi.razorpay_project.payment_service.gateway;

import com.inquizi.razorpay_project.payment_service.gateway.dto.PaymentRequest;
import com.inquizi.razorpay_project.payment_service.gateway.dto.PaymentResult;

import java.util.UUID;

public interface PaymentAdapter {

    PaymentResult initiate(PaymentRequest request);

    PaymentResult capture(UUID paymentId);
}

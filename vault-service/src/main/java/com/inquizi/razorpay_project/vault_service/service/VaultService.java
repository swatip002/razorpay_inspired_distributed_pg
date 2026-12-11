package com.inquizi.razorpay_project.vault_service.service;

import com.inquizi.razorpay_project.common_lib.dto.PaymentProcessorResponse;
import com.inquizi.razorpay_project.common_lib.entity.Money;
import com.inquizi.razorpay_project.vault_service.dto.TokenizeRequest;
import com.inquizi.razorpay_project.vault_service.dto.TokenizeResponse;

import java.util.Map;
import java.util.UUID;

public interface VaultService {

    TokenizeResponse tokenize(TokenizeRequest request, UUID merchantId);

    PaymentProcessorResponse charge(UUID paymentId, String token, Money amount, Map<String, Object> methodDetails);
}

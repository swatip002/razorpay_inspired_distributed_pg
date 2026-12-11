package com.inquizi.razorpay_project.common_lib.dto;

import com.inquizi.razorpay_project.common_lib.entity.Money;

import java.util.Map;
import java.util.UUID;

/**
 * Feign contract for payment-service -> vault-service. Carries only the token, never the PAN
 */

public record VaultChargeRequest(
        UUID paymentId,
        String token,
        Money amount,
        Map<String, Object> methodDetails
) {
}

package com.inquizi.razorpay_project.merchant_service.dto.response;

import com.inquizi.razorpay_project.common_lib.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
        UUID id,
        String keyId,
        String keySecret,
        Environment environment
) {
}

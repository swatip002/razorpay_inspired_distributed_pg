package com.inquizi.razorpay_project.merchant_service.dto.request;


import com.inquizi.razorpay_project.common_lib.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}

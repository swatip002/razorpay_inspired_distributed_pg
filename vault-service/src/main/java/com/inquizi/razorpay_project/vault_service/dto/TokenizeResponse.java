package com.inquizi.razorpay_project.vault_service.dto;

import com.inquizi.razorpay_project.common_lib.enums.CardBrand;

public record TokenizeResponse(
        String token,
        String lastFour,
        CardBrand brand,
        Integer expiryMonth,
        Integer expiryYear
) {
}

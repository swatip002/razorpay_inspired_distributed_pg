package com.inquizi.razorpay_project.merchant_service.dto.response;



import com.inquizi.razorpay_project.common_lib.enums.BusinessType;
import com.inquizi.razorpay_project.common_lib.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}

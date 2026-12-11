package com.inquizi.razorpay_project.merchant_service.mapper;

import com.inquizi.razorpay_project.merchant_service.dto.request.MerchantSignupRequest;
import com.inquizi.razorpay_project.merchant_service.dto.response.MerchantResponse;
import com.inquizi.razorpay_project.merchant_service.entity.Merchant;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerchantMapper {

    Merchant toEntityFromSignupRequest(MerchantSignupRequest request);
    MerchantResponse toResponse(Merchant merchant);
}

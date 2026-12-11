package com.inquizi.razorpay_project.payment_service.mapper;

import com.inquizi.razorpay_project.payment_service.dto.response.OrderResponse;
import com.inquizi.razorpay_project.payment_service.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {
    OrderResponse toResponse(OrderRecord orderRecord);
}

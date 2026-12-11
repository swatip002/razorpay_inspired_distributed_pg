package com.inquizi.razorpay_project.payment_service.service;

import com.inquizi.razorpay_project.payment_service.dto.request.CreateOrderRequest;
import com.inquizi.razorpay_project.payment_service.dto.response.OrderResponse;
import com.inquizi.razorpay_project.payment_service.dto.response.PaymentResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderResponse create(UUID merchantId, CreateOrderRequest request);

    OrderResponse getById(UUID merchantId, UUID orderId);

    List<PaymentResponse> listPayments(UUID merchantId, UUID orderId);

    OrderResponse cancel(UUID merchantId, UUID orderId);
}

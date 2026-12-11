package com.inquizi.razorpay_project.payment_service.api;

import com.inquizi.razorpay_project.common_lib.dto.PaymentSettlementView;
import com.inquizi.razorpay_project.payment_service.entity.Payment;

import java.util.List;
import java.util.UUID;

public interface PaymentLookupService {

    List<PaymentSettlementView> findUnsettledCapturedPayments(UUID merchantId);

    void markSettled(List<UUID> paymentList);
}

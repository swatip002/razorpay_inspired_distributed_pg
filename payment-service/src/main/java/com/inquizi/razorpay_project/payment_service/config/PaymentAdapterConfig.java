package com.inquizi.razorpay_project.payment_service.config;

import com.inquizi.razorpay_project.common_lib.enums.PaymentMethod;
import com.inquizi.razorpay_project.payment_service.gateway.PaymentAdapter;
import com.inquizi.razorpay_project.payment_service.gateway.adapter.CardPaymentAdapter;
import com.inquizi.razorpay_project.payment_service.gateway.adapter.NetBankingAdapter;
import com.inquizi.razorpay_project.payment_service.gateway.adapter.UpiPaymentAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@RequiredArgsConstructor
@Configuration
public class PaymentAdapterConfig {

    private final NetBankingAdapter netBankingAdapter;
    private final CardPaymentAdapter cardPaymentAdapter;
    private final UpiPaymentAdapter upiPaymentAdapter;

    @Bean
    public Map<PaymentMethod, PaymentAdapter> paymentAdapters(){

        return Map.of(
                PaymentMethod.CARD, cardPaymentAdapter,
                PaymentMethod.NETBANKING, netBankingAdapter,
                PaymentMethod.UPI, upiPaymentAdapter
        );
    }
}

package com.inquizi.razorpay_project.operations_service.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.util.UUID;

@Embeddable
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SettlementPaymentId {
    private UUID settlementId;

    private UUID paymentId;

}

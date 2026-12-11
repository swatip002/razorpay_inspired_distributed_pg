package com.inquizi.razorpay_project.operations_service.settlement;


import com.inquizi.razorpay_project.common_lib.entity.Money;
import com.inquizi.razorpay_project.operations_service.settlement.dto.BankTransferResult;

import java.util.UUID;

public interface BankTransferProcessor {

    BankTransferResult initiate(UUID settlementId, UUID merchantId, Money amount,
                                String bankAccount, String ifsc);
}

package com.inquizi.razorpay_project.payment_service.stateMachine;

import com.inquizi.razorpay_project.common_lib.enums.PaymentActor;
import com.inquizi.razorpay_project.common_lib.enums.PaymentEvent;
import com.inquizi.razorpay_project.common_lib.enums.PaymentStatus;
import com.inquizi.razorpay_project.payment_service.entity.Payment;
import com.inquizi.razorpay_project.payment_service.entity.PaymentTransitionLog;
import com.inquizi.razorpay_project.payment_service.repository.PaymentTransitionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentTransitionService {

    private final PaymentTransitionLogRepository paymentTransitionLogRepository;
    private final PaymentStateMachine paymentStateMachine;

    public PaymentStatus apply(Payment payment, PaymentEvent event) {
        PaymentStatus next = paymentStateMachine.transition(payment.getStatus(), event);

        PaymentTransitionLog log = PaymentTransitionLog.builder()
                .payment(payment)
                .fromStatus(payment.getStatus())
                .event(event)
                .toStatus(next)
                .actor(PaymentActor.SYSTEM) //TODO: fetch merchant context to identify actor
                .occurredAt(LocalDateTime.now())
                .build();
        payment.setStatus(next);
        paymentTransitionLogRepository.save(log);
        return next;
    }
}

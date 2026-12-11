package com.inquizi.razorpay_project.merchant_service.repository;

import com.inquizi.razorpay_project.common_lib.enums.MerchantStatus;
import com.inquizi.razorpay_project.merchant_service.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MerchantRepository extends JpaRepository<Merchant, UUID> {
    boolean existsByEmail(String email);

    List<Merchant> findByStatus(MerchantStatus merchantStatus);
}
